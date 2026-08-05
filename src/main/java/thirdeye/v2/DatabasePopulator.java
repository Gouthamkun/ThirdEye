package thirdeye.v2;

import software.amazon.awssdk.services.rekognition.RekognitionClient;
import software.amazon.awssdk.services.rekognition.model.*;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.core.sync.RequestBody;
import java.io.File;

public class DatabasePopulator {
    public static void main(String[] args) {
        // Names of the criminal photo files you want to index
        String[] criminalPhotos = {"criminal_1.png", "criminal_2.png", "criminal_3.png"};
        
        S3Client s3 = AwsConfig.getS3Client();
        RekognitionClient rek = AwsConfig.getRekognitionClient();

        for (String photoName : criminalPhotos) {
            try {
                File photo = new File(photoName);
                if (!photo.exists()) {
                    System.out.println("Skipping " + photoName + " because file is not in project root.");
                    continue;
                }

                // 1. Upload to S3 (Criminals go into 'database/' prefix)
                System.out.println("Uploading " + photoName + " to S3...");
                s3.putObject(builder -> builder.bucket(AwsConfig.BUCKET_NAME).key("database/" + photoName),
                        RequestBody.fromFile(photo));

                // 2. Index in Rekognition
                System.out.println("Indexing " + photoName + " into Collection: " + AwsConfig.COLLECTION_ID);
                IndexFacesResponse indexResponse = rek.indexFaces(builder -> builder
                        .collectionId(AwsConfig.COLLECTION_ID)
                        .image(img -> img.s3Object(s3o -> s3o.bucket(AwsConfig.BUCKET_NAME).name("database/" + photoName)))
                        .externalImageId(photoName.replace(".png", ""))
                        .detectionAttributes(Attribute.ALL)
                        .build());
                
                if (!indexResponse.faceRecords().isEmpty()) {
                    System.out.println("Successfully indexed: " + photoName + " (Face ID: " + indexResponse.faceRecords().get(0).face().faceId() + ")");
                } else {
                    System.out.println("Warning: No face detected in " + photoName);
                }
                
            } catch (Exception e) {
                System.err.println("CRITICAL ERROR indexing " + photoName + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}
