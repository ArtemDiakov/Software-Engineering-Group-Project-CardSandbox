package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import uk.ac.aber.dcs.gp16.System.Settings;

public class SettingMenuController extends BaseController {
    public boolean isRecording;

    @FXML
    private ImageView Background;

    @FXML
    private ImageView MusicOn;

    @FXML
    private ImageView MusicOff;

    @FXML
    private ImageView SFXOn;

    @FXML
    private ImageView SFXOff;

    @FXML
    private ImageView Pause;

    @FXML
    private ImageView play;

    public void initialize() {
        // Defensive: Check if gameSetup and settings have been set.
        if (BaseController.gameSetup == null || settings == null) {
            System.out.println("Warning: gameSetup or settings is not initialized in SettingMenuController.");
            return;
        }

        Background.setImage(BaseController.gameSetup.getBackground());

        // Set SFX visibility according to settings
        if (settings.isSfx()) {
            SFXOn.setVisible(true);
            SFXOff.setVisible(false);
        } else {
            SFXOn.setVisible(false);
            SFXOff.setVisible(true);
        }

        // Set Music visibility according to settings
        if (settings.isMusic()) {
            MusicOn.setVisible(true);
            MusicOff.setVisible(false);
        } else {
            MusicOn.setVisible(false);
            MusicOff.setVisible(true);
        }
    }

    @FXML
    public void ExitButtonClicked() {
        // Check if gameSetup is initialized before using it
        if (BaseController.gameSetup != null && gameSetup.isGameStarted()) {
            sceneManager.changeScene("CurrentGameMenu.fxml");
        } else {
            sceneManager.changeScene("MainMenu.fxml");
        }
    }

    // Called via FXML event wiring using fx:id or onAction
    public void PlayClicked() {
        Pause.setVisible(true);
        play.setVisible(false);
    }

    public void PausedClicked() {
        Pause.setVisible(false);
        play.setVisible(true);
    }

    @FXML
    public void SFXOnPressed(){
        SFXOn.setVisible(false);
        SFXOff.setVisible(true);
        settings.setSfx(false);
        sounds.setSfxOn(false);
    }

    @FXML
    public void SFXOffPressed(){
        SFXOn.setVisible(true);
        SFXOff.setVisible(false);
        settings.setSfx(true);
        sounds.setSfxOn(true);
        sounds.playButtonSound(); // Feedback
    }

    @FXML
    public void MusicOnPressed(){
        sounds.playButtonSound();
        MusicOn.setVisible(false);
        MusicOff.setVisible(true);
        settings.setMusic(false);
        sounds.setMusicOn(false); // Stop music
    }

    @FXML
    public void MusicOffPressed(){
        sounds.playButtonSound();
        MusicOn.setVisible(true);
        MusicOff.setVisible(false);
        settings.setMusic(true);
        sounds.setMusicOn(true); // Resume music
    }

}
