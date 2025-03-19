package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class MainMenuController implements SceneManaged{
    private SceneManager sceneManager;

    // Set the SceneManager instance from the main app
    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    // Button click handler
    @FXML
    private void PlayButtonClicked() {
        sceneManager.changeScene("JokerMenu.fxml");
    }
}