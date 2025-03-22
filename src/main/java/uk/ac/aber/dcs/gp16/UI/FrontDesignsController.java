package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;

public class FrontDesignsController extends BaseController {
    @FXML
    public void ExitPressed(){
        sceneManager.changeScene("CardDesignsMenu.fxml");
    }
    @FXML
    public void SpecificClicked(){
        sceneManager.changeScene("SpecificMenu.fxml");
    }
    @FXML
    public void AllClicked() {
        // Create a DirectoryChooser for selecting the image folder
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select Card Image Folder");
        File selectedFolder = directoryChooser.showDialog(null); // No need to reference event source

        if (selectedFolder != null) {
            loadCardImages(selectedFolder);
        }
    }

    private void loadCardImages(File folder) {
        // Get all image files (png, jpg, jpeg, gif, bmp, etc.) from the folder
        File[] imageFiles = folder.listFiles((dir, name) ->
                name.toLowerCase().endsWith(".png") ||
                        name.toLowerCase().endsWith(".jpg") ||
                        name.toLowerCase().endsWith(".jpeg") ||
                        name.toLowerCase().endsWith(".gif") ||
                        name.toLowerCase().endsWith(".bmp")
        );

        if (imageFiles != null) {
            for (int i = 0; i < imageFiles.length; i++) {
                File imageFile = imageFiles[i];
                // Convert file to URI and create an image
                Image cardImage = new Image(imageFile.toURI().toString());

                // Set the image in the game setup
                BaseController.gameSetup.setCardFrontByID(i, cardImage);
            }
        } else {
            System.out.println("No image files found in the folder.");
        }
    }








    @FXML
    public void RestoreClicked(){
        BaseController.gameSetup.resetCardFronts();
        BaseController.gameSetup.resetcardBack();
    }
}
