package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;

public class MainMenuController extends BaseController {
    private SceneManager sceneManager;
    // Set the SceneManager instance from the main app
    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }
    public void initialize() {
        BaseController.sounds.getInstance().playBackgroundMusic();
    }

    // Button click handler
    @FXML
    private void PlayButtonClicked() {
        sounds.playButtonSound();
        sceneManager.changeScene("JokerMenu.fxml");
    }

    @FXML
    private void SettingsButtonClicked() {
        sounds.playButtonSound();
        sceneManager.changeScene("SettingsMenu.fxml");
    }
    @FXML
    private void ExitPressed(){
        sounds.playButtonSound();
        System.exit(0);
    }

}