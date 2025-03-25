package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

public class MainMenuController extends BaseController {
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

    @FXML
    private void SettingsButtonClicked() {sceneManager.changeScene("SettingsMenu.fxml"); }

}