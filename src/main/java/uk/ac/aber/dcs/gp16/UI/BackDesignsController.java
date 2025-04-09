package uk.ac.aber.dcs.gp16.UI;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;

public class BackDesignsController extends BaseController {
    @FXML
    private ImageView CardBackDisplay;
    @FXML
    private ImageView Background;
    @FXML
    private ImageView InvalidFile;
    @FXML
    public void initialize() {
        Background.setImage(BaseController.gameSetup.getBackground());
        CardBackDisplay.setImage(BaseController.gameSetup.getCardsBack());
        InvalidFile.setVisible(false);
    }
    @FXML
    public void BackUploadDesign(){
        sounds.playButtonSound();
        // Create FileChooser
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select an Image");

        // Set file filter (only allow images)
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        // Show file chooser
        File selectedFile = fileChooser.showOpenDialog(new Stage());
        if (selectedFile != null) {
            // Convert file to JavaFX Image
            Image image = new Image(selectedFile.toURI().toString());
            if(image.getWidth() > image.getHeight()){
                InvalidFile.setVisible(true);
                System.out.println("Image is too large.");
                PauseTransition delay = new PauseTransition(Duration.seconds(2));
                delay.setOnFinished(event -> InvalidFile.setVisible(false));
                delay.play();
            }
            else{
                // Pass image to gameSetup
                BaseController.gameSetup.setCardsBack(image);
                CardBackDisplay.setImage(BaseController.gameSetup.getCardsBack());
            }
        }
    }
    @FXML
    public void ExitClicked(){
        sounds.playButtonSound();
        sceneManager.changeScene("CardDesignsMenu.fxml");
    }
    @FXML
    public void RestoreToDefault(){
        sounds.playButtonSound();
        BaseController.gameSetup.resetcardBack();
        CardBackDisplay.setImage(BaseController.gameSetup.getCardsBack());
    }
}
