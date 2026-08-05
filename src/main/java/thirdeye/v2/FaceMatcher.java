package thirdeye.v2;

import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.rekognition.RekognitionClient;
import software.amazon.awssdk.services.rekognition.model.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class FaceMatcher {

    /**
     * Searches for a face in a sketch image against the AWS Rekognition collection.
     * Parses metadata from externalImageId and fetches the original mugshot from S3.
     */
    public static MatchResult searchFace(String imagePath) {
        try {
            System.out.println("FaceMatcher: Local Image Search @ " + imagePath);
            byte[] imageBytes = Files.readAllBytes(Paths.get(imagePath));
            
            RekognitionClient rekClient = AwsConfig.getRekognitionClient();

            Image image = Image.builder()
                    .bytes(SdkBytes.fromByteArray(imageBytes))
                    .build();

            // Search Request: Get up to 10 matches with 0 threshold for manual filtering
            SearchFacesByImageRequest request = SearchFacesByImageRequest.builder()
                    .collectionId(AwsConfig.COLLECTION_ID)
                    .image(image)
                    .maxFaces(10)
                    .faceMatchThreshold(0F) 
                    .build();

            SearchFacesByImageResponse response = rekClient.searchFacesByImage(request);
            
            // DEBUG: Print full response
            System.out.println("DEBUG FULL AWS RESPONSE: " + response);

            List<FaceMatch> matches = response.faceMatches();
            if (matches == null || matches.isEmpty()) {
                System.out.println("FaceMatcher: Zero matches returned from AWS.");
                return null;
            }

            FaceMatch bestMatch = null;
            float highestSimilarity = 0;

            for (FaceMatch match : matches) {
                float similarity = match.similarity();
                String extId = match.face().externalImageId();
                
                System.out.println("Checking match: " + extId + " | Similarity: " + similarity + "%");

                // 🔥 STRICT FILTER: Must be >= 90% and the highest among candidates
                if (similarity >= 90 && similarity > highestSimilarity) {
                    highestSimilarity = similarity;
                    bestMatch = match;
                }
            }

            if (bestMatch != null) {
                Face face = bestMatch.face();
                String externalId = face.externalImageId();
                
                System.out.println("FINAL MATCH SELECTED: " + externalId + " | Similarity: " + highestSimilarity + "%");

                if (externalId == null || externalId.isEmpty()) {
                    System.err.println("FaceMatcher WARNING: Best match has NULL externalImageId.");
                    return null;
                }

                // Parse the ID: expected format "Name_Last_Crime_City"
                String[] parts = externalId.split("_");
                String name = "Unknown";
                String crime = "Unregistered";
                String city = "N/A";

                if (parts.length >= 4) {
                    name = parts[0] + " " + parts[1];
                    crime = parts[2];
                    city = parts[3];
                } else {
                    name = externalId.replace("_", " ");
                }

                // Fetch original image from S3 for the BEST match
                byte[] mugshotBytes = S3ImageFetcher.fetchCriminalImage(externalId);

                return new MatchResult(externalId, name, crime, city, highestSimilarity, mugshotBytes);
            }

            System.out.println("FaceMatcher: No match found above the strict 90% threshold.");
            return null;

        } catch (Exception e) {
            System.err.println("FaceMatcher CRITICAL Failure: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}
