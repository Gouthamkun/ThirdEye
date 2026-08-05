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
import java.util.logging.Logger;
import javafx.embed.swing.SwingFXUtils;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javax.imageio.ImageIO;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.rekognition.RekognitionClient;

/**
 * FXML Controller class
 *
 * @author Akash Sahu
 */
public class DashboardController implements Initializable {

    @FXML
    private AnchorPane guideline;
    @FXML
    private AnchorPane toolkit;
    @FXML
    private ImageView head;
    @FXML
    private ImageView hair;
    @FXML
    private ImageView eyes;
    @FXML
    private ImageView eyebrows;
    @FXML
    private ImageView nose;
    @FXML
    private ImageView lips;
    @FXML
    private ImageView mustach;
    @FXML
    private ImageView more;
    @FXML
    private ScrollPane elements_panel;
    @FXML
    private AnchorPane head_elements;
    @FXML
    private AnchorPane sketch;
    @FXML
    private AnchorPane menu_tab;
    @FXML
    private Rectangle save_btn;
    @FXML
    private Rectangle reset_btn;
    @FXML
    private Rectangle compare_btn;
    @FXML
    private AnchorPane element_anchor;
    @FXML
    private AnchorPane hair_elements;
    @FXML
    private AnchorPane eyes_elements;
    @FXML
    private AnchorPane eyebrows_elements;
    @FXML
    private AnchorPane nose_elements;
    @FXML
    private AnchorPane lips_elements;
    @FXML
    private AnchorPane mustach_elements;
    @FXML
    private AnchorPane more_elements;
    @FXML
    private ImageView head_e_1;
    @FXML
    private ImageView head_e_2;
    @FXML
    private ImageView hair_e_1;
    @FXML
    private ImageView hair_e_2;
    @FXML
    private ImageView eyes_e_1;
    @FXML
    private ImageView eyes_e_2;
    @FXML
    private ImageView eyeb_e_1;
    @FXML
    private ImageView eyeb_e_2;
    @FXML
    private ImageView nose_e_1;
    @FXML
    private ImageView nose_e_2;
    @FXML
    private ImageView lips_e_1;
    @FXML
    private ImageView lips_e_2;
    @FXML
    private ImageView must_e_1;
    @FXML
    private ImageView must_e_2;
    @FXML
    private ImageView more_e_1;
    @FXML
    private ImageView more_e_2;
    @FXML
    private AnchorPane alignment;
    @FXML
    private ImageView head_s_1;
    @FXML
    private ImageView head_s_2;
    @FXML
    private ImageView hair_s_1;
    @FXML
    private ImageView hair_s_2;
    @FXML
    private ImageView eyes_s_1;
    @FXML
    private ImageView eyes_s_2;
    @FXML
    private ImageView eyeb_s_1;
    @FXML
    private ImageView eyeb_s_2;
    @FXML
    private ImageView nose_s_1;
    @FXML
    private ImageView nose_s_2;
    @FXML
    private ImageView lips_s_1;
    @FXML
    private ImageView lips_s_2;
    @FXML
    private ImageView must_s_1;
    @FXML
    private ImageView must_s_2;
    @FXML
    private ImageView more_s_1;
    @FXML
    private ImageView more_s_2;
    @FXML
    private Rectangle head_del;
    @FXML
    private Rectangle hair_del;
    @FXML
    private Rectangle eyes_del;
    @FXML
    private Rectangle eyeb_del;
    @FXML
    private Rectangle nose_del;
    @FXML
    private Rectangle lips_del;
    @FXML
    private Rectangle must_del;
    @FXML
    private Rectangle more_del;
    @FXML
    private ImageView head_e_3;
    @FXML
    private ImageView head_e_4;
    @FXML
    private ImageView head_e_5;
    @FXML
    private ImageView head_e_6;
    @FXML
    private ImageView head_e_7;
    @FXML
    private ImageView head_e_8;
    @FXML
    private ImageView head_e_9;
    @FXML
    private ImageView head_e_10;
    @FXML
    private ImageView hair_e_3;
    @FXML
    private ImageView hair_e_4;
    @FXML
    private ImageView hair_e_5;
    @FXML
    private ImageView hair_e_6;
    @FXML
    private ImageView hair_e_7;
    @FXML
    private ImageView hair_e_8;
    @FXML
    private ImageView hair_e_9;
    @FXML
    private ImageView hair_e_10;
    @FXML
    private ImageView hair_e_11;
    @FXML
    private ImageView hair_e_12;
    @FXML
    private ImageView eyes_e_3;
    @FXML
    private ImageView eyes_e_4;
    @FXML
    private ImageView eyes_e_5;
    @FXML
    private ImageView eyes_e_6;
    @FXML
    private ImageView eyes_e_7;
    @FXML
    private ImageView eyes_e_8;
    @FXML
    private ImageView eyes_e_9;
    @FXML
    private ImageView eyes_e_10;
    @FXML
    private ImageView eyes_e_11;
    @FXML
    private ImageView eyes_e_12;
    @FXML
    private ImageView eyeb_e_3;
    @FXML
    private ImageView eyeb_e_4;
    @FXML
    private ImageView eyeb_e_5;
    @FXML
    private ImageView eyeb_e_6;
    @FXML
    private ImageView eyeb_e_7;
    @FXML
    private ImageView eyeb_e_8;
    @FXML
    private ImageView eyeb_e_9;
    @FXML
    private ImageView eyeb_e_10;
    @FXML
    private ImageView eyeb_e_11;
    @FXML
    private ImageView eyeb_e_12;
    @FXML
    private ImageView nose_e_3;
    @FXML
    private ImageView nose_e_4;
    @FXML
    private ImageView nose_e_5;
    @FXML
    private ImageView nose_e_6;
    @FXML
    private ImageView nose_e_7;
    @FXML
    private ImageView nose_e_8;
    @FXML
    private ImageView nose_e_9;
    @FXML
    private ImageView nose_e_10;
    @FXML
    private ImageView nose_e_11;
    @FXML
    private ImageView nose_e_12;
    @FXML
    private ImageView lips_e_3;
    @FXML
    private ImageView lips_e_4;
    @FXML
    private ImageView lips_e_5;
    @FXML
    private ImageView lips_e_6;
    @FXML
    private ImageView lips_e_7;
    @FXML
    private ImageView lips_e_8;
    @FXML
    private ImageView lips_e_9;
    @FXML
    private ImageView lips_e_10;
    @FXML
    private ImageView lips_e_11;
    @FXML
    private ImageView lips_e_12;
    @FXML
    private ImageView must_e_3;
    @FXML
    private ImageView must_e_4;
    @FXML
    private ImageView must_e_5;
    @FXML
    private ImageView must_e_6;
    @FXML
    private ImageView must_e_7;
    @FXML
    private ImageView must_e_8;
    @FXML
    private ImageView must_e_9;
    @FXML
    private ImageView must_e_10;
    @FXML
    private ImageView must_e_11;
    @FXML
    private ImageView must_e_12;
    @FXML
    private ImageView more_s_5;
    @FXML
    private ImageView more_s_6;
    @FXML
    private ImageView head_s_3;
    @FXML
    private ImageView head_s_4;
    @FXML
    private ImageView head_s_5;
    @FXML
    private ImageView head_s_6;
    @FXML
    private ImageView head_s_7;
    @FXML
    private ImageView head_s_8;
    @FXML
    private ImageView head_s_9;
    @FXML
    private ImageView head_s_10;
    @FXML
    private ImageView more_s_3;
    @FXML
    private ImageView more_s_4;
    @FXML
    private ImageView hair_s_3;
    @FXML
    private ImageView hair_s_4;
    @FXML
    private ImageView hair_s_5;
    @FXML
    private ImageView hair_s_6;
    @FXML
    private ImageView hair_s_7;
    @FXML
    private ImageView hair_s_8;
    @FXML
    private ImageView hair_s_9;
    @FXML
    private ImageView hair_s_10;
    @FXML
    private ImageView hair_s_11;
    @FXML
    private ImageView hair_s_12;
    @FXML
    private ImageView eyes_s_3;
    @FXML
    private ImageView eyes_s_4;
    @FXML
    private ImageView eyes_s_5;
    @FXML
    private ImageView eyes_s_6;
    @FXML
    private ImageView eyes_s_7;
    @FXML
    private ImageView eyes_s_8;
    @FXML
    private ImageView eyes_s_9;
    @FXML
    private ImageView eyes_s_10;
    @FXML
    private ImageView eyes_s_11;
    @FXML
    private ImageView eyes_s_12;
    @FXML
    private ImageView eyeb_s_3;
    @FXML
    private ImageView eyeb_s_4;
    @FXML
    private ImageView eyeb_s_5;
    @FXML
    private ImageView eyeb_s_6;
    @FXML
    private ImageView eyeb_s_7;
    @FXML
    private ImageView eyeb_s_8;
    @FXML
    private ImageView eyeb_s_9;
    @FXML
    private ImageView eyeb_s_10;
    @FXML
    private ImageView eyeb_s_11;
    @FXML
    private ImageView eyeb_s_12;
    @FXML
    private ImageView nose_s_3;
    @FXML
    private ImageView nose_s_4;
    @FXML
    private ImageView nose_s_5;
    @FXML
    private ImageView nose_s_6;
    @FXML
    private ImageView nose_s_7;
    @FXML
    private ImageView nose_s_8;
    @FXML
    private ImageView nose_s_9;
    @FXML
    private ImageView nose_s_10;
    @FXML
    private ImageView nose_s_11;
    @FXML
    private ImageView nose_s_12;
    @FXML
    private ImageView lips_s_3;
    @FXML
    private ImageView lips_s_4;
    @FXML
    private ImageView lips_s_5;
    @FXML
    private ImageView lips_s_6;
    @FXML
    private ImageView lips_s_7;
    @FXML
    private ImageView lips_s_8;
    @FXML
    private ImageView lips_s_9;
    @FXML
    private ImageView lips_s_10;
    @FXML
    private ImageView lips_s_11;
    @FXML
    private ImageView lips_s_12;
    @FXML
    private ImageView must_s_3;
    @FXML
    private ImageView must_s_4;
    @FXML
    private ImageView must_s_5;
    @FXML
    private ImageView must_s_6;
    @FXML
    private ImageView must_s_7;
    @FXML
    private ImageView must_s_8;
    @FXML
    private ImageView must_s_9;
    @FXML
    private ImageView must_s_10;
    @FXML
    private ImageView must_s_11;
    @FXML
    private ImageView must_s_12;
    @FXML
    private ImageView more_e_3;
    @FXML
    private ImageView more_e_4;
    @FXML
    private ImageView more_e_5;
    @FXML
    private ImageView more_e_6;

    /**
     * Initializes the controller class.
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
         //DECLARE DRAG AND MOVE TO FX:ID
        dragSketch();
    }    
    
    //DRAG AND MOVE CODE Class
    public void drag(MouseEvent event) {
        Node n = (Node)event.getSource();
        n.setTranslateX(n.getTranslateX() + event.getX());
        n.setTranslateY(n.getTranslateY() + event.getY());
    }
    
    //Drag Event assigned to each fx:id in the canvas
    public void dragSketch() {
        head_s_1.setOnMouseDragged(event -> drag(event));
        head_s_2.setOnMouseDragged(event -> drag(event));
        head_s_3.setOnMouseDragged(event -> drag(event));
        head_s_4.setOnMouseDragged(event -> drag(event));
        head_s_5.setOnMouseDragged(event -> drag(event));
        head_s_6.setOnMouseDragged(event -> drag(event));
        head_s_7.setOnMouseDragged(event -> drag(event));
        head_s_8.setOnMouseDragged(event -> drag(event));
        head_s_9.setOnMouseDragged(event -> drag(event));
        head_s_10.setOnMouseDragged(event -> drag(event));
             
        hair_s_1.setOnMouseDragged(event -> drag(event));
        hair_s_2.setOnMouseDragged(event -> drag(event));
        hair_s_3.setOnMouseDragged(event -> drag(event));
        hair_s_4.setOnMouseDragged(event -> drag(event));
        hair_s_5.setOnMouseDragged(event -> drag(event));
        hair_s_6.setOnMouseDragged(event -> drag(event));
        hair_s_7.setOnMouseDragged(event -> drag(event));
        hair_s_8.setOnMouseDragged(event -> drag(event));
        hair_s_9.setOnMouseDragged(event -> drag(event));
        hair_s_10.setOnMouseDragged(event -> drag(event));
        hair_s_11.setOnMouseDragged(event -> drag(event));
        hair_s_12.setOnMouseDragged(event -> drag(event));
        
        eyes_s_1.setOnMouseDragged(event -> drag(event));
        eyes_s_2.setOnMouseDragged(event -> drag(event));
        eyes_s_3.setOnMouseDragged(event -> drag(event));
        eyes_s_4.setOnMouseDragged(event -> drag(event));
        eyes_s_5.setOnMouseDragged(event -> drag(event));
        eyes_s_6.setOnMouseDragged(event -> drag(event));
        eyes_s_7.setOnMouseDragged(event -> drag(event));
        eyes_s_8.setOnMouseDragged(event -> drag(event));
        eyes_s_9.setOnMouseDragged(event -> drag(event));
        eyes_s_10.setOnMouseDragged(event -> drag(event));
        eyes_s_11.setOnMouseDragged(event -> drag(event));
        eyes_s_12.setOnMouseDragged(event -> drag(event));
        
        eyeb_s_1.setOnMouseDragged(event -> drag(event));
        eyeb_s_2.setOnMouseDragged(event -> drag(event));
        eyeb_s_3.setOnMouseDragged(event -> drag(event));
        eyeb_s_4.setOnMouseDragged(event -> drag(event));
        eyeb_s_5.setOnMouseDragged(event -> drag(event));
        eyeb_s_6.setOnMouseDragged(event -> drag(event));
        eyeb_s_7.setOnMouseDragged(event -> drag(event));
        eyeb_s_8.setOnMouseDragged(event -> drag(event));
        eyeb_s_9.setOnMouseDragged(event -> drag(event));
        eyeb_s_10.setOnMouseDragged(event -> drag(event));
        eyeb_s_11.setOnMouseDragged(event -> drag(event));
        eyeb_s_12.setOnMouseDragged(event -> drag(event));
        
        lips_s_1.setOnMouseDragged(event -> drag(event));
        lips_s_2.setOnMouseDragged(event -> drag(event));
        lips_s_3.setOnMouseDragged(event -> drag(event));
        lips_s_4.setOnMouseDragged(event -> drag(event));
        lips_s_5.setOnMouseDragged(event -> drag(event));
        lips_s_6.setOnMouseDragged(event -> drag(event));
        lips_s_7.setOnMouseDragged(event -> drag(event));
        lips_s_8.setOnMouseDragged(event -> drag(event));
        lips_s_9.setOnMouseDragged(event -> drag(event));
        lips_s_10.setOnMouseDragged(event -> drag(event));
        lips_s_11.setOnMouseDragged(event -> drag(event));
        lips_s_12.setOnMouseDragged(event -> drag(event));
        
        nose_s_1.setOnMouseDragged(event -> drag(event));
        nose_s_2.setOnMouseDragged(event -> drag(event));
        nose_s_3.setOnMouseDragged(event -> drag(event));
        nose_s_4.setOnMouseDragged(event -> drag(event));
        nose_s_5.setOnMouseDragged(event -> drag(event));
        nose_s_6.setOnMouseDragged(event -> drag(event));
        nose_s_7.setOnMouseDragged(event -> drag(event));
        nose_s_8.setOnMouseDragged(event -> drag(event));
        nose_s_9.setOnMouseDragged(event -> drag(event));
        nose_s_10.setOnMouseDragged(event -> drag(event));
        nose_s_11.setOnMouseDragged(event -> drag(event));
        nose_s_12.setOnMouseDragged(event -> drag(event));
        
        must_s_1.setOnMouseDragged(event -> drag(event));
        must_s_2.setOnMouseDragged(event -> drag(event));
        must_s_3.setOnMouseDragged(event -> drag(event));
        must_s_4.setOnMouseDragged(event -> drag(event));
        must_s_5.setOnMouseDragged(event -> drag(event));
        must_s_6.setOnMouseDragged(event -> drag(event));
        must_s_7.setOnMouseDragged(event -> drag(event));
        must_s_8.setOnMouseDragged(event -> drag(event));
        must_s_9.setOnMouseDragged(event -> drag(event));
        must_s_10.setOnMouseDragged(event -> drag(event));
        must_s_11.setOnMouseDragged(event -> drag(event));
        must_s_12.setOnMouseDragged(event -> drag(event));
        
        more_s_1.setOnMouseDragged(event -> drag(event));
        more_s_2.setOnMouseDragged(event -> drag(event));
        more_s_3.setOnMouseDragged(event -> drag(event));
        more_s_4.setOnMouseDragged(event -> drag(event));
        more_s_5.setOnMouseDragged(event -> drag(event));
        more_s_6.setOnMouseDragged(event -> drag(event));
    }

    //Save Sketch to Image Code Class
    public String save_img() {
        try {
            java.io.File dir = new java.io.File("saved_sketches");
            if (!dir.exists()) {
                dir.mkdir();
            }
            
            Image snapshot = sketch.snapshot(null, null);
            java.io.File file = new java.io.File(dir, "sketch_" + System.currentTimeMillis() + ".png");
            ImageIO.write(SwingFXUtils.fromFXImage(snapshot, null), "png", file);
            
            return file.getAbsolutePath();
        } catch (Exception ex) {
            System.err.println("Error while saving sketch: " + ex.getMessage());
            ex.printStackTrace();
            return null;
        }
    }

    @FXML //toolkit elements to show
    private void toolKit(MouseEvent event) {
        if(event.getSource()==head) {
            head_elements.setVisible(true);
            hair_elements.setVisible(false);
            eyes_elements.setVisible(false);
            eyebrows_elements.setVisible(false);
            nose_elements.setVisible(false);
            lips_elements.setVisible(false);
            mustach_elements.setVisible(false);
            more_elements.setVisible(false);
        } else if(event.getSource()==hair) {
            head_elements.setVisible(false);
            hair_elements.setVisible(true);
            eyes_elements.setVisible(false);
            eyebrows_elements.setVisible(false);
            nose_elements.setVisible(false);
            lips_elements.setVisible(false);
            mustach_elements.setVisible(false);
            more_elements.setVisible(false);
        } else if(event.getSource()==eyes) {
            head_elements.setVisible(false);
            hair_elements.setVisible(false);
            eyes_elements.setVisible(true);
            eyebrows_elements.setVisible(false);
            nose_elements.setVisible(false);
            lips_elements.setVisible(false);
            mustach_elements.setVisible(false);
            more_elements.setVisible(false);
        } else if(event.getSource()==eyebrows) {
            head_elements.setVisible(false);
            hair_elements.setVisible(false);
            eyes_elements.setVisible(false);
            eyebrows_elements.setVisible(true);
            nose_elements.setVisible(false);
            lips_elements.setVisible(false);
            mustach_elements.setVisible(false);
            more_elements.setVisible(false);
        } else if(event.getSource()==nose) {
            head_elements.setVisible(false);
            hair_elements.setVisible(false);
            eyes_elements.setVisible(false);
            eyebrows_elements.setVisible(false);
            nose_elements.setVisible(true);
            lips_elements.setVisible(false);
            mustach_elements.setVisible(false);
            more_elements.setVisible(false);
        } else if(event.getSource()==lips) {
            head_elements.setVisible(false);
            hair_elements.setVisible(false);
            eyes_elements.setVisible(false);
            eyebrows_elements.setVisible(false);
            nose_elements.setVisible(false);
            lips_elements.setVisible(true);
            mustach_elements.setVisible(false);
            more_elements.setVisible(false);
        } else if(event.getSource()==mustach) {
            head_elements.setVisible(false);
            hair_elements.setVisible(false);
            eyes_elements.setVisible(false);
            eyebrows_elements.setVisible(false);
            nose_elements.setVisible(false);
            lips_elements.setVisible(false);
            mustach_elements.setVisible(true);
            more_elements.setVisible(false);
        } else if(event.getSource()==more) {
            head_elements.setVisible(false);
            hair_elements.setVisible(false);
            eyes_elements.setVisible(false);
            eyebrows_elements.setVisible(false);
            nose_elements.setVisible(false);
            lips_elements.setVisible(false);
            mustach_elements.setVisible(false);
            more_elements.setVisible(true);
        }
    }

    @FXML //Save the sketch to image
    private void onSave(MouseEvent event) {
        System.out.println("SAVE clicked");
        String path = save_img();
        if (path != null) {
            System.out.println("Sketch saved successfully at: " + path);
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText(null);
            alert.setContentText("Sketch saved successfully to:\n" + path);
            alert.showAndWait();
        }
    }
    
    @FXML
    private void onCompare(MouseEvent event) {
        System.out.println("Compare button clicked");
        
        // 1. MUST CAPTURE SNAPSHOT ON FX APPLICATION THREAD
        String localPath = save_img();
        
        if (localPath == null) {
            javafx.application.Platform.runLater(() -> {
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Failed to capture sketch image locally.");
                alert.show();
            });
            return;
        }

        // Disable button to prevent multiple clicks
        compare_btn.setDisable(true);
        
        // 2. Start background thread for AWS operations
        new Thread(() -> {
            try {
                System.out.println("Background thread: Searching AWS collection...");
                
                // Use the new FaceMatcher utility for searching
                MatchResult result = FaceMatcher.searchFace(localPath);
                
                // Update UI on JavaFX thread
                javafx.application.Platform.runLater(() -> {
                    if (result != null) {
                        showResultWindow(result);
                    } else {
                        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                        alert.setTitle("Result");
                        alert.setHeaderText("No Match Found");
                        alert.setContentText("No criminal found with similarity above 90%");
                        alert.showAndWait();
                    }
                    compare_btn.setDisable(false);
                });

            } catch (Throwable e) {
                System.err.println("ERROR in onCompare flow:");
                e.printStackTrace();

                javafx.application.Platform.runLater(() -> {
                    javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
                    alert.setTitle("System Error");
                    alert.setHeaderText("AWS Integration Failure");
                    alert.setContentText("Error: " + e.getMessage());
                    alert.showAndWait();
                    compare_btn.setDisable(false);
                });
            }
        }).start();
    }

    /**
     * Loads the ResultView.fxml and displays suspect details in a new window.
     */
    private void showResultWindow(MatchResult result) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/thirdeye/v2/ResultView.fxml"));
            javafx.scene.Parent root = loader.load();
            
            ResultController controller = loader.getController();
            controller.setMatchData(result);
            
            Stage stage = new Stage();
            stage.setTitle("Criminal Identity Verified");
            stage.setScene(new Scene(root));
            stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.show();
            
        } catch (IOException e) {
            System.err.println("Could not open Result Window: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // --- REAL AWS PIPELINE METHODS ---

    // S3 IMAGE UPLOAD
    private String uploadToS3(String localFilePath) {
        System.out.println("Uploading image to S3...");
        java.io.File file = new java.io.File(localFilePath);
        String key = file.getName();
        
        AwsConfig.getS3Client().putObject(
            software.amazon.awssdk.services.s3.model.PutObjectRequest.builder()
                .bucket(AwsConfig.BUCKET_NAME)
                .key(key)
                .build(),
            software.amazon.awssdk.core.sync.RequestBody.fromFile(file)
        );
        return key;
    }

    // CREATE COLLECTION
    private void createCollection(String collectionId) {
        try {
            AwsConfig.getRekognitionClient().createCollection(
                software.amazon.awssdk.services.rekognition.model.CreateCollectionRequest.builder()
                    .collectionId(collectionId)
                    .build()
            );
        } catch (Exception e) {
            // Collection likely already exists, ignore
        }
    }

    // INDEX REAL IMAGES (DATABASE SETUP)
    public void indexFaces(String localFilePath, String externalImageId) {
        // First upload real image to S3 to index it
        String s3ImageKey = uploadToS3(localFilePath);
        
        System.out.println("Indexing face into collection...");
        AwsConfig.getRekognitionClient().indexFaces(
            software.amazon.awssdk.services.rekognition.model.IndexFacesRequest.builder()
                .collectionId(AwsConfig.COLLECTION_ID)
                .image(software.amazon.awssdk.services.rekognition.model.Image.builder()
                    .s3Object(software.amazon.awssdk.services.rekognition.model.S3Object.builder().bucket(AwsConfig.BUCKET_NAME).name(s3ImageKey).build())
                    .build())
                .externalImageId(externalImageId)
                .detectionAttributes(software.amazon.awssdk.services.rekognition.model.Attribute.ALL)
                .build()
        );
    }

    // SEARCH USING SKETCH (CORE LOGIC)
    private void searchFacesByImage(String s3ImageKey) {
        // Redundant version replaced by searchFacesByImageReal
    }

    @FXML //Reset the sketch and delete all element
    private void onReset(MouseEvent event) {
        head_s_1.setVisible(false);
        head_s_2.setVisible(false);
        head_s_3.setVisible(false);
        head_s_4.setVisible(false);
        head_s_5.setVisible(false);
        head_s_6.setVisible(false);
        head_s_7.setVisible(false);
        head_s_8.setVisible(false);
        head_s_9.setVisible(false);
        head_s_10.setVisible(false);
                
        hair_s_1.setVisible(false);
        hair_s_2.setVisible(false);
        hair_s_3.setVisible(false);
        hair_s_4.setVisible(false);
        hair_s_5.setVisible(false);
        hair_s_6.setVisible(false);
        hair_s_7.setVisible(false);
        hair_s_8.setVisible(false);
        hair_s_9.setVisible(false);
        hair_s_10.setVisible(false);
        hair_s_11.setVisible(false);
        hair_s_12.setVisible(false);
                
        eyes_s_1.setVisible(false);
        eyes_s_2.setVisible(false);
        eyes_s_3.setVisible(false);
        eyes_s_4.setVisible(false);
        eyes_s_5.setVisible(false);
        eyes_s_6.setVisible(false);
        eyes_s_7.setVisible(false);
        eyes_s_8.setVisible(false);
        eyes_s_9.setVisible(false);
        eyes_s_10.setVisible(false);
        eyes_s_11.setVisible(false);
        eyes_s_12.setVisible(false);
                
        eyeb_s_1.setVisible(false);
        eyeb_s_2.setVisible(false);
        eyeb_s_3.setVisible(false);
        eyeb_s_4.setVisible(false);
        eyeb_s_5.setVisible(false);
        eyeb_s_6.setVisible(false);
        eyeb_s_7.setVisible(false);
        eyeb_s_8.setVisible(false);
        eyeb_s_9.setVisible(false);
        eyeb_s_10.setVisible(false);
        eyeb_s_11.setVisible(false);
        eyeb_s_12.setVisible(false);
                
        lips_s_1.setVisible(false);
        lips_s_2.setVisible(false);
        lips_s_3.setVisible(false);
        lips_s_4.setVisible(false);
        lips_s_5.setVisible(false);
        lips_s_6.setVisible(false);
        lips_s_7.setVisible(false);
        lips_s_8.setVisible(false);
        lips_s_9.setVisible(false);
        lips_s_10.setVisible(false);
        lips_s_11.setVisible(false);
        lips_s_12.setVisible(false);
                
        nose_s_1.setVisible(false);
        nose_s_2.setVisible(false);
        nose_s_3.setVisible(false);
        nose_s_4.setVisible(false);
        nose_s_5.setVisible(false);
        nose_s_6.setVisible(false);
        nose_s_7.setVisible(false);
        nose_s_8.setVisible(false);
        nose_s_9.setVisible(false);
        nose_s_10.setVisible(false);
        nose_s_11.setVisible(false);
        nose_s_12.setVisible(false);
                
        must_s_1.setVisible(false);
        must_s_2.setVisible(false);
        must_s_3.setVisible(false);
        must_s_4.setVisible(false);
        must_s_5.setVisible(false);
        must_s_6.setVisible(false);
        must_s_7.setVisible(false);
        must_s_8.setVisible(false);
        must_s_9.setVisible(false);
        must_s_10.setVisible(false);
        must_s_11.setVisible(false);
        must_s_12.setVisible(false);
                
        more_s_1.setVisible(false);
        more_s_2.setVisible(false);
        more_s_3.setVisible(false);
        more_s_4.setVisible(false);
        more_s_5.setVisible(false);
        more_s_6.setVisible(false);
    }

        // Select the Elements to Show on CANVAS
        @FXML
        private void onHeadSelect(MouseEvent event) {
            if(event.getSource()==head_del) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_1) {
                head_s_1.setVisible(true);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_2) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(true);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_3) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(true);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_4) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(true);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_5) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(true);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_6) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(true);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_7) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(true);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_8) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(true);
                head_s_9.setVisible(false);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_9) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(true);
                head_s_10.setVisible(false);
            } else if(event.getSource()==head_e_10) {
                head_s_1.setVisible(false);
                head_s_2.setVisible(false);
                head_s_3.setVisible(false);
                head_s_4.setVisible(false);
                head_s_5.setVisible(false);
                head_s_6.setVisible(false);
                head_s_7.setVisible(false);
                head_s_8.setVisible(false);
                head_s_9.setVisible(false);
                head_s_10.setVisible(true);
            }
        }

        @FXML
        private void onHairSelect(MouseEvent event) {
            if(event.getSource()==hair_del) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_1) {
                hair_s_1.setVisible(true);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_2) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(true);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_3) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(true);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_4) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(true);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_5) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(true);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_6) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(true);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_7) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(true);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_8) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(true);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_9) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(true);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_10) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(true);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_11) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(true);
                hair_s_12.setVisible(false);
            } else if(event.getSource()==hair_e_12) {
                hair_s_1.setVisible(false);
                hair_s_2.setVisible(false);
                hair_s_3.setVisible(false);
                hair_s_4.setVisible(false);
                hair_s_5.setVisible(false);
                hair_s_6.setVisible(false);
                hair_s_7.setVisible(false);
                hair_s_8.setVisible(false);
                hair_s_9.setVisible(false);
                hair_s_10.setVisible(false);
                hair_s_11.setVisible(false);
                hair_s_12.setVisible(true);
            } 
        }

        @FXML
        private void onEyesSelect(MouseEvent event) {
            if(event.getSource()==eyes_del) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_1) {
                eyes_s_1.setVisible(true);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_2) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(true);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_3) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(true);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_4) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_5) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(true);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_6) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(true);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_7) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(true);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_8) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(true);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_9) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(true);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_10) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(true);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_11) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(false);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(true);
                eyes_s_12.setVisible(false);
            } else if(event.getSource()==eyes_e_12) {
                eyes_s_1.setVisible(false);
                eyes_s_2.setVisible(false);
                eyes_s_3.setVisible(false);
                eyes_s_4.setVisible(true);
                eyes_s_5.setVisible(false);
                eyes_s_6.setVisible(false);
                eyes_s_7.setVisible(false);
                eyes_s_8.setVisible(false);
                eyes_s_9.setVisible(false);
                eyes_s_10.setVisible(false);
                eyes_s_11.setVisible(false);
                eyes_s_12.setVisible(true);
            } 
        }

        @FXML
        private void onEyeBSelect(MouseEvent event) {
            if(event.getSource()==eyeb_del) {
                eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_1) {
                eyeb_s_1.setVisible(true);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_2) {
                eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(true);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_3) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(true);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_4) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(true);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_5) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(true);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_6) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(true);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_7) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(true);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_8) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(true);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_9) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(true);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_10) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(true);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_11) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(true);
                eyeb_s_12.setVisible(false);
            } else if(event.getSource()==eyeb_e_12) {
                 eyeb_s_1.setVisible(false);
                eyeb_s_2.setVisible(false);
                eyeb_s_3.setVisible(false);
                eyeb_s_4.setVisible(false);
                eyeb_s_5.setVisible(false);
                eyeb_s_6.setVisible(false);
                eyeb_s_7.setVisible(false);
                eyeb_s_8.setVisible(false);
                eyeb_s_9.setVisible(false);
                eyeb_s_10.setVisible(false);
                eyeb_s_11.setVisible(false);
                eyeb_s_12.setVisible(true);
            } 
        }

        @FXML
        private void onNoseSelect(MouseEvent event) {
            if(event.getSource()==nose_del) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_1) {
                nose_s_1.setVisible(true);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_2) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(true);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_3) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(true);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_4) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(true);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_5) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(true);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_6) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(true);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_7) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(true);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_8) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(true);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_9) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(true);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_10) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(true);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_11) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(true);
                nose_s_12.setVisible(false);
            } else if(event.getSource()==nose_e_12) {
                nose_s_1.setVisible(false);
                nose_s_2.setVisible(false);
                nose_s_3.setVisible(false);
                nose_s_4.setVisible(false);
                nose_s_5.setVisible(false);
                nose_s_6.setVisible(false);
                nose_s_7.setVisible(false);
                nose_s_8.setVisible(false);
                nose_s_9.setVisible(false);
                nose_s_10.setVisible(false);
                nose_s_11.setVisible(false);
                nose_s_12.setVisible(true);
            } 
        }

        @FXML
        private void onLipsSelect(MouseEvent event) {
            if(event.getSource()==lips_del) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_1) {
                lips_s_1.setVisible(true);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_2) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(true);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_3) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(true);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_4) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(true);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_5) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(true);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_6) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(true);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_7) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(true);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_8) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(true);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_9) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(true);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_10) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(true);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_11) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(true);
                lips_s_12.setVisible(false);
            } else if(event.getSource()==lips_e_12) {
                lips_s_1.setVisible(false);
                lips_s_2.setVisible(false);
                lips_s_3.setVisible(false);
                lips_s_4.setVisible(false);
                lips_s_5.setVisible(false);
                lips_s_6.setVisible(false);
                lips_s_7.setVisible(false);
                lips_s_8.setVisible(false);
                lips_s_9.setVisible(false);
                lips_s_10.setVisible(false);
                lips_s_11.setVisible(false);
                lips_s_12.setVisible(true);
            } 
        }

        @FXML
        private void onMustSelect(MouseEvent event) {
            if(event.getSource()==must_del) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_1) {
                must_s_1.setVisible(true);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_2) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(true);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_3) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(true);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_4) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(true);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_5) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(true);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_6) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(true);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_7) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(true);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_8) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(true);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_9) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(true);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_10) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(true);
                must_s_11.setVisible(false);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_11) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(true);
                must_s_12.setVisible(false);
            } else if(event.getSource()==must_e_12) {
                must_s_1.setVisible(false);
                must_s_2.setVisible(false);
                must_s_3.setVisible(false);
                must_s_4.setVisible(false);
                must_s_5.setVisible(false);
                must_s_6.setVisible(false);
                must_s_7.setVisible(false);
                must_s_8.setVisible(false);
                must_s_9.setVisible(false);
                must_s_10.setVisible(false);
                must_s_11.setVisible(false);
                must_s_12.setVisible(true);
            } 
        }

        @FXML
        private void onMoreSelect(MouseEvent event) {
            if(event.getSource()==more_del) {
                more_s_1.setVisible(false);
                more_s_2.setVisible(false);
                more_s_3.setVisible(false);
                more_s_4.setVisible(false);
                more_s_5.setVisible(false);
                more_s_6.setVisible(false);
            } else if(event.getSource()==more_e_1) {
                more_s_1.setVisible(true);
                more_s_2.setVisible(false);
                more_s_3.setVisible(false);
                more_s_4.setVisible(false);
            } else if(event.getSource()==more_e_2) {
                more_s_1.setVisible(true);
                more_s_2.setVisible(true);
                more_s_3.setVisible(false);
                more_s_4.setVisible(false);
            } else if(event.getSource()==more_e_3) {
                more_s_1.setVisible(false);
                more_s_2.setVisible(false);
                more_s_3.setVisible(true);
                more_s_4.setVisible(false);
            } else if(event.getSource()==more_e_4) {
                more_s_1.setVisible(false);
                more_s_2.setVisible(false);
                more_s_3.setVisible(true);
                more_s_4.setVisible(true);
            } else if(event.getSource()==more_e_5) {
                more_s_5.setVisible(true);
                more_s_6.setVisible(false);
            } else if(event.getSource()==more_e_6) {
                more_s_5.setVisible(false);
                more_s_6.setVisible(true);
            } 
        }
    
}
