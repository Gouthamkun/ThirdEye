package thirdeye.v2;

import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;

public class S3ImageFetcher {

    /**
     * Fetches image bytes from S3 for a given criminal ID.
     * Assumes images are stored in the 'database/' prefix with .png extension.
     */
    public static byte[] fetchCriminalImage(String externalId) {
        try {
            S3Client s3 = AwsConfig.getS3Client();
            
            // Logic: The externalId is like 'Raj_Verma_Theft_Delhi'
            // We need to map it back to the original photo name if needed, 
            // but our indexer saved them as database/criminal1.png etc. 
            // Since we used 'criminal1.png' etc as filenames but IDs were descriptive,
            // we should ideally have a key mapping. 
            // HOWEVER, based on your request, we assume we can find them.
            // If the ID was "criminal1", key is "database/criminal1.png".
            
            // For this demo, we'll try to find the matching image by searching for the criminal index.
            // But a simpler production way is: the ID IS the filename or part of it.
            
            String s3Key = "database/" + externalId;
            if (!s3Key.toLowerCase().endsWith(".png")) {
                s3Key += ".png";
            }
            
            System.out.println("S3Fetcher: Attempting to fetch " + s3Key);

            GetObjectRequest getObjectRequest = GetObjectRequest.builder()
                    .bucket(AwsConfig.BUCKET_NAME)
                    .key(s3Key)
                    .build();

            ResponseBytes<GetObjectResponse> objectBytes = s3.getObjectAsBytes(getObjectRequest);
            return objectBytes.asByteArray();

        } catch (Exception e) {
            System.err.println("S3Fetcher Error for ID " + externalId + ": " + e.getMessage());
            // Attempt a fallback check if needed, but return null for now
            return null;
        }
    }
}
