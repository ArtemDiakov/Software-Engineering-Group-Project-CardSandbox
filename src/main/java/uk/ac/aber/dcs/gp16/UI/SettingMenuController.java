package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import uk.ac.aber.dcs.gp16.System.Application;

public class SettingMenuController implements SceneController {
    private SceneManager sceneManager;
    private Application app;

    @FXML
    public void initialize() {
        app = Application.getInstance(); // Get the application instance
        if (app != null) {
            sceneManager = app.getSceneManager(); // Get SceneManager from Application
        }
    }

    public boolean isRecording;

    @Override
    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    @FXML
    public void RecordButtonClicked() {
        sceneManager.changeScene("SettingsMenu.fxml");
    }

    @FXML
    private ImageView Pause;

    @FXML
    private ImageView play;

    @FXML
    public void ExitButtonClicked() {
        sceneManager.changeScene("MainMenu.fxml");
    }

    public void PlayClicked(MouseEvent event) {
        Pause.setVisible(true);
        play.setVisible(false);
    }

    public void PausedClicked(MouseEvent event) {
        Pause.setVisible(false);
        play.setVisible(true);
    }
}

    




