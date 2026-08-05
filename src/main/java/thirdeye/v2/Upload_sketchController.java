/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package thirdeye.v2;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.embed.swing.SwingFXUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javax.imageio.ImageIO;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

/**
 * FXML Controller class
 *
 * @author Akash Sahu
 */
public class Upload_sketchController implements Initializable {

    @FXML
    private TextField filePathField;
    
    @FXML
    private Button browseButton;
    
    @FXML
    private Button uploadButton;
    
    @FXML
    private Label statusLabel;
    
    private File selectedFile;
    private Stage dialogStage;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Initialize button actions
        browseButton.setOnAction(this::handleBrowseButtonAction);
        uploadButton.setOnAction(this::handleUploadButtonAction);
    }    

    @FXML
    private void handleBrowseButtonAction(ActionEvent event) {
        System.out.println("Browse button clicked");
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Sketch Image");
        fileChooser.getExtensionFilters().addAll(
            new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
        );
        selectedFile = fileChooser.showOpenDialog(dialogStage);
        if (selectedFile != null) {
            filePathField.setText(selectedFile.getAbsolutePath());
            statusLabel.setText("Selected: " + selectedFile.getName());
            System.out.println("File selected: " + selectedFile.getAbsolutePath());
        } else {
            statusLabel.setText("No file selected");
            System.out.println("No file selected");
        }
    }

    @FXML
    private void handleUploadButtonAction(ActionEvent event) {
        System.out.println("Upload button clicked");
        if (selectedFile == null) {
            showAlert("Error", "Please select a file to upload");
            return;
        }
        
        // Disable UI during processing
        browseButton.setDisable(true);
        uploadButton.setDisable(true);
        statusLabel.setText("Uploading...");
        
        javafx.concurrent.Task<Void> uploadTask = new javafx.concurrent.Task<Void>() {
            @Override
            protected Void call() throws Exception {
                try {
                    System.out.println("Starting upload process");
                    System.out.println("S3 Client: " + thirdeye.v2.AwsConfig.getS3Client());
                    System.out.println("Rekognition Client: " + thirdeye.v2.AwsConfig.getRekognitionClient());
                    
                    // Upload to S3
                    String fileName = selectedFile.getName();
                    System.out.println("Uploading file: " + fileName);
                    
                    thirdeye.v2.AwsConfig.getS3Client().putObject(
                        PutObjectRequest.builder()
                            .bucket(thirdeye.v2.AwsConfig.BUCKET_NAME)
                            .key("sketches/" + fileName)
                            .build(),
                        RequestBody.fromFile(selectedFile)
                    );
                    
                    System.out.println("Upload successful to S3");
                    
                     // Index face in Rekognition
                     System.out.println("Indexing face in Rekognition collection: " + thirdeye.v2.AwsConfig.COLLECTION_ID);
                     thirdeye.v2.AwsConfig.getRekognitionClient().indexFaces(
                         software.amazon.awssdk.services.rekognition.model.IndexFacesRequest.builder()
                             .collectionId(thirdeye.v2.AwsConfig.COLLECTION_ID)
                             .image(
                                 software.amazon.awssdk.services.rekognition.model.Image.builder()
                                     .s3Object(
                                         software.amazon.awssdk.services.rekognition.model.S3Object.builder()
                                             .bucket(thirdeye.v2.AwsConfig.BUCKET_NAME)
                                             .name("sketches/" + fileName)
                                             .build()
                                     )
                                     .build()
                             )
                             .externalImageId(fileName)
                             .detectionAttributes(software.amazon.awssdk.services.rekognition.model.Attribute.ALL)
                             .build()
                     );
                    
                    System.out.println("Face indexing successful");
                    return null;
                } catch (Throwable t) {    // Catch Throwable to safeguard against missing dependency Errors like NoClassDefFoundError
                    throw new Exception(t); // Propagate as Exception so Task.setOnFailed triggers
                }
            }
        };

        uploadTask.setOnSucceeded(e -> {
            statusLabel.setText("Upload Successful");
            showAlert("Success", "Sketch uploaded and indexed successfully!\nFile: " + selectedFile.getName());
            browseButton.setDisable(false);
            uploadButton.setDisable(false);
        });

        uploadTask.setOnFailed(e -> {
            Throwable error = uploadTask.getException();
            System.err.println("Error during upload process:");
            if (error != null) error.printStackTrace();
            
            statusLabel.setText("Upload Failed");
            showAlert("Error", "Upload failed: " + (error != null ? error.getMessage() : "Unknown Error"));
            browseButton.setDisable(false);
            uploadButton.setDisable(false);
        });

        new Thread(uploadTask, "AWS-Upload-Thread").start();
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }
}