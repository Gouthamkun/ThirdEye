package thirdeye.v2;

import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.rekognition.RekognitionClient;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.http.urlconnection.UrlConnectionHttpClient;

public class AwsConfig {

    // Global AWS Settings
    public static final String BUCKET_NAME = "thirdeye-face-bucket-us-372666940264-us-east-1-an";
    public static final String COLLECTION_ID = "thirdeye-collection";
    public static final Region AWS_REGION = Region.US_EAST_1;

    /**
     * Provides AWS credentials using DefaultProvider (CLI/Env/IAM).
     */
    public static DefaultCredentialsProvider getCredentialsProvider() {
        return DefaultCredentialsProvider.create();
    }

    /**
     * S3 Client initialized with URL Connection to prevent Netty/Apache conflicts.
     */
    public static S3Client getS3Client() {
        return S3Client.builder()
                .region(AWS_REGION)
                .credentialsProvider(getCredentialsProvider())
                .httpClientBuilder(UrlConnectionHttpClient.builder())
                .build();
    }

    /**
     * Rekognition Client initialized with URL Connection.
     */
    public static RekognitionClient getRekognitionClient() {
        return RekognitionClient.builder()
                .region(AWS_REGION)
                .credentialsProvider(getCredentialsProvider())
                .httpClientBuilder(UrlConnectionHttpClient.builder())
                .build();
    }
}
