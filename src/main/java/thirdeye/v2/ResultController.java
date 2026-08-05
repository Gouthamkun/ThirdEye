package thirdeye.v2;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.ByteArrayInputStream;

public class ResultController {

    @FXML private ImageView criminalImageView;
    @FXML private Label nameLabel;
    @FXML private Label crimeLabel;
    @FXML private Label cityLabel;
    @FXML private Label similarityLabel;

    /**
     * Initializes the view with match results.
     * Takes the MatchResult object and populates UI elements.
     */
    public void setMatchData(MatchResult result) {
        nameLabel.setText(result.getName());
        crimeLabel.setText(result.getCrime());
        cityLabel.setText(result.getCity());
        similarityLabel.setText(String.format("%.2f%% Similarity Match", result.getSimilarity()));

        // Convert byte[] mugshot from S3 into JavaFX Image
        if (result.getImageBytes() != null && result.getImageBytes().length > 0) {
            try {
                Image img = new Image(new ByteArrayInputStream(result.getImageBytes()));
                criminalImageView.setImage(img);
            } catch (Exception e) {
                System.err.println("Error rendering criminal image: " + e.getMessage());
            }
        }
    }
}
