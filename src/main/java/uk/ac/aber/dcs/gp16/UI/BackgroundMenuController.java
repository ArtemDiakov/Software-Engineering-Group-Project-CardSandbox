package uk.ac.aber.dcs.gp16.UI;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;
import uk.ac.aber.dcs.gp16.System.CurrentGame;

import java.io.File;

public class BackgroundMenuController extends BaseController {
    @FXML
    private ImageView InvalidFile;
    @FXML
    private ImageView Background;
    public void initialize() {
        InvalidFile.setVisible(false);
        Background.setImage(BaseController.gameSetup.getBackground());
    }


    @FXML
    private void UploadBackground(){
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
            if(image.getHeight() > image.getWidth()){
                InvalidFile.setVisible(true);
                System.out.println("Image is too large.");
                PauseTransition delay = new PauseTransition(Duration.seconds(2));
                delay.setOnFinished(event -> InvalidFile.setVisible(false));
                delay.play();
            }
            else{
                BaseController.gameSetup.setBackground(image);
                Background.setImage(gameSetup.getBackground());
            }
        }
    }

    @FXML
    private void RestoreClicked(){
        sounds.playButtonSound();
        BaseController.gameSetup.resetBackground();
        Background.setImage(gameSetup.getBackground());
    }

    @FXML
    private void ExitClicked(){
        sounds.playButtonSound();
        sceneManager.changeScene("CardDesignsMenu.fxml");
    }



    CurrentGame currentGame = new CurrentGame();

    @FXML
    private AnchorPane root; // fx:id = "root" in FXML


    @FXML
    private void ContinueClicked(){
        sounds.playButtonSound();
        BaseController.gameSetup.startGame();
        sceneManager.changeScene("CurrentGameMenu.fxml");
    }

}
