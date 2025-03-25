package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import uk.ac.aber.dcs.gp16.System.Application;

public class SettingMenuController extends BaseController {
    public boolean isRecording;

    @FXML
    private ImageView Background;

    @FXML
    public void RecordButtonClicked() {
        sceneManager.changeScene("SettingsMenu.fxml");
    }

    @FXML
    private ImageView Pause;

    @FXML
    private ImageView play;

    public void initialize() {
        Background.setImage(BaseController.gameSetup.getBackground());
    }

    @FXML
    public void ExitButtonClicked() {
        sceneManager.changeScene("MainMenu.fxml");
    }

   // public void PlayClicked(MouseEvent event) { // we dont need these mouse events, if you set the fxid of the play button in scenebuilder to the name of your function e.g. PlayClicked, it will work
    //i have done this one for you but i will leave the other for you ~ kye
   public void PlayClicked() {
        Pause.setVisible(true);
        play.setVisible(false);
    }

    public void PausedClicked() {
        Pause.setVisible(false);
        play.setVisible(true);
    }
}

    




