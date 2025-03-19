package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;

public class JokerMenuController implements SceneController {
    private SceneManager sceneManager;

    @Override
    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    @FXML
    public void MenuButtonClicked() {
        sceneManager.changeScene("MainMenu.fxml");
    }
}
