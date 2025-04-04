package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.DirectoryChooser;
import javafx.stage.FileChooser;

import java.io.File;
import java.net.URI;
import java.nio.file.Path;
import java.util.List;

public class FrontDesignsController extends BaseController {
    @FXML
    private ImageView Background;
    public void initialize() {
        Background.setImage(BaseController.gameSetup.getBackground());
    }
    @FXML
    public void ExitPressed(){
        sounds.playButtonSound();
        sceneManager.changeScene("CardDesignsMenu.fxml");
    }
    @FXML
    public void SpecificClicked(){
        sounds.playButtonSound();
        sceneManager.changeScene("SpecificMenu.fxml");
    }
    @FXML
    public void AllClicked() {
        sounds.playButtonSound();
        // Create a DirectoryChooser for selecting the image folder
        DirectoryChooser directoryChooser = new DirectoryChooser();
        directoryChooser.setTitle("Select Card Image Folder");
        File selectedFolder = directoryChooser.showDialog(null); // No need to reference event source

        if (selectedFolder != null) {
            BaseController.gameSetup.setMultipleCardFront(selectedFolder);
        }
    }

    @FXML
    public void RestoreClicked(){
        sounds.playButtonSound();
        BaseController.gameSetup.resetCardFronts();
    }
}
