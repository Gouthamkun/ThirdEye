# AWS Infrastructure Setup - ThirdEye

This guide provides instructions to initialize the AWS resources required for the face matching pipeline in ThirdEye.

---

## 1. AWS Services Required

1. **Amazon S3**: Used to host the criminal face database (under the `database/` folder prefix) and sketch queries (under `sketches/`).
2. **Amazon Rekognition**: Matches and indexes faces using biometric feature vectors.

---

## 2. Setting up S3

1. **Create S3 Bucket**:
   Create a bucket in the `us-east-1` region (or the region specified in `AwsConfig.java`):
   ```bash
   aws s3api create-bucket --bucket thirdeye-face-bucket-us-372666940264-us-east-1-an --region us-east-1
   ```

2. **Add Folder Prefixes**:
   Create two folders inside the bucket:
   - `database/` (for storing original criminal mugshots)
   - `sketches/` (for temporary operator query uploads)

---

## 3. Setting up Rekognition Collection

AWS Rekognition stores face signatures in logical groups called **Collections**. Create the collection reference:

```bash
aws rekognition create-collection --collection-id thirdeye-collection --region us-east-1
```

---

## 4. Database Population & Indexing

To upload and index criminal face mugshots into the AWS Rekognition collection, the application includes a utility class `DatabasePopulator.java`. 

1. Place your target criminal mugshot PNG files (e.g. `criminal_1.png`, `criminal_2.png`) in the root directory.
2. Run the populator:
   ```bash
   mvn exec:java -Dexec.mainClass="thirdeye.v2.DatabasePopulator"
   ```

### Populator Process Flow
```mermaid
graph TD
    Start([Run DatabasePopulator]) --> FindFiles[Locate criminal_x.png in Root]
    FindFiles --> S3Upload[Upload to S3: database/criminal_x.png]
    S3Upload --> RekoIndex[Index Face in Rekognition Collection]
    RekoIndex --> SaveExternalId[Set ExternalImageId = 'criminal_x']
    SaveExternalId --> Success[Suspect Biometric Vector Indexed]
```

---

## 5. Security & IAM Policies

Ensure the IAM user executing the application has a policy allowing the following permissions:

```json
{
    "Version": "2012-10-17",
    "Statement": [
        {
            "Effect": "Allow",
            "Action": [
                "s3:PutObject",
                "s3:GetObject"
            ],
            "Resource": "arn:aws:s3:::thirdeye-face-bucket-us-372666940264-us-east-1-an/*"
        },
        {
            "Effect": "Allow",
            "Action": [
                "rekognition:IndexFaces",
                "rekognition:SearchFacesByImage"
            ],
            "Resource": "arn:aws:rekognition:us-east-1:*:collection/thirdeye-collection"
        }
    ]
}
```
