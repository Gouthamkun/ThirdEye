# Face Recognition Pipeline - ThirdEye

ThirdEye connects local canvas compositing with cloud-based computer vision. This document details the step-by-step pipeline of S3 storage indexing and AWS Rekognition search matches.

---

## Face Recognition Pipeline Workflow

```mermaid
graph TD
    Start([Canvas Composite Complete]) --> TakeSnapshot[Generate Local Image PNG Snapshot]
    TakeSnapshot --> ReadBytes[Convert Image to SdkBytes array]
    ReadBytes --> LoadRekClient[Initialize AWS Rekognition Client]
    
    LoadRekClient --> SearchRequest[Create SearchFacesByImageRequest]
    SearchRequest --> SearchParam[Set maxFaces=10, Threshold=0F]
    SearchParam --> RunSearch[Execute searchFacesByImage]
    
    RunSearch --> GetMatches[Retrieve List of FaceMatch candidates]
    GetMatches --> LoopMatches[Iterate matches & read Similarity Score]
    
    LoopMatches --> ThresholdCheck{Similarity Score >= 90%?}
    ThresholdCheck -->|Yes| UpdateBestMatch[Select highest score candidate as BestMatch]
    ThresholdCheck -->|No| SkipMatch[Filter out candidate]
    
    UpdateBestMatch --> CheckNull{Is BestMatch NULL?}
    CheckNull -->|Yes| ResultNone[Return 'No Match Found' Notification]
    
    CheckNull -->|No| ReadMetadata[Retrieve externalImageId metadata]
    ReadMetadata --> ParseMetadata[Parse ID: 'First_Last_Crime_City']
    ParseMetadata --> S3Fetch[Retrieve Original Mugshot from S3 Bucket]
    S3Fetch --> Render[Display Result Profile UI]
```

---

## 1. Sketch Image Upload
When the operator triggers comparison, the canvas layout executes a snapshot export. The resulting image bytes are loaded into an AWS `Image` object:
```java
byte[] imageBytes = Files.readAllBytes(Paths.get(imagePath));
Image image = Image.builder()
        .bytes(SdkBytes.fromByteArray(imageBytes))
        .build();
```

---

## 2. Face Matching Request (Rekognition)
The application calls `searchFacesByImage` on the collection target. The threshold is set to `0F` to receive all possible matches, allowing the Java client to perform fine-grained filtering:
```java
SearchFacesByImageRequest request = SearchFacesByImageRequest.builder()
        .collectionId(AwsConfig.COLLECTION_ID)
        .image(image)
        .maxFaces(10)
        .faceMatchThreshold(0F) 
        .build();
SearchFacesByImageResponse response = rekClient.searchFacesByImage(request);
```

---

## 3. Strict Threshold Filtering (90% Confidence)
The pipeline iterates through returned matches. To prevent false positives, it implements a **strict 90% similarity cutoff**. The highest-scoring candidate above 90% is selected:
```java
for (FaceMatch match : response.faceMatches()) {
    float similarity = match.similarity();
    String extId = match.face().externalImageId();
    if (similarity >= 90 && similarity > highestSimilarity) {
        highestSimilarity = similarity;
        bestMatch = match;
    }
}
```

---

## 4. Metadata Parsing Schema
Because AWS Rekognition does not store user profiles directly, ThirdEye uses the `externalImageId` string field as a flat-file database record key.
When criminal profiles are indexed, their filenames conform to:
`[FirstName]_[LastName]_[Crime]_[City]` (e.g. `Raj_Verma_Theft_Delhi.png`).

The match pipeline parses this metadata:
- Splitting the string by `_` delimiters.
- Extracting index properties: First Name, Last Name, Crime, and City.
- Locating the original suspect mugshot on S3 under `database/Raj_Verma_Theft_Delhi.png`.
