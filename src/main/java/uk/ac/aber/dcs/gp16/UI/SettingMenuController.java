package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import uk.ac.aber.dcs.gp16.System.Settings;
import javafx.scene.control.Alert;  // For the Alert class
import javafx.scene.control.Alert.AlertType;  // For Alert types
import javafx.scene.control.ButtonType;  // For ButtonType (used in your Yes/No buttons)
import javafx.scene.control.ButtonBar;
import javafx.stage.FileChooser;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class SettingMenuController extends BaseController {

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

    @FXML
    private ImageView GridOn;

    @FXML
    private ImageView GridOff;

    @FXML
    private ImageView Menu;

    public void initialize() {
        // Defensive: Check if gameSetup and settings have been set.
        if (BaseController.gameSetup == null || settings == null) {
            System.out.println("Warning: gameSetup or settings is not initialized in SettingMenuController.");
            return;
        }
        if (BaseController.gameSetup.isGameStarted()){
            Menu.setVisible(true);
        }
        else{
            Menu.setVisible(false);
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

        if (settings.isRecording()) {
            play.setVisible(false);
            Pause.setVisible(true);
        }
        else{
            play.setVisible(true);
            Pause.setVisible(false);
        }

        if (settings.isGrid()) {
            GridOn.setVisible(true);
            GridOff.setVisible(false);
        }
        else {
            GridOn.setVisible(false);
            GridOff.setVisible(true);
        }
    }
    @FXML
    private void MenuPressed(){
        sounds.playButtonSound();
        BaseController.gameSetup.setGameStarted(false);
        sceneManager.changeScene("MainMenu.fxml");
    }

    @FXML
    public void ExitButtonClicked() {
        sounds.playButtonSound();
        // Check if gameSetup is initialized before using it
        if (BaseController.gameSetup != null && gameSetup.isGameStarted()) {
            sceneManager.changeScene("CurrentGameMenu.fxml");
        } else {
            sceneManager.changeScene("MainMenu.fxml");
        }
    }

    // Called via FXML event wiring using fx:id or onAction
    public void PlayClicked() {
        sounds.playButtonSound();
        settings.setRecording(true);
        Pause.setVisible(true);
        play.setVisible(false);
        recorder.startRecording();
        BaseController.recorder.startRecording();
    }

    public void PausedClicked() {
        sounds.playButtonSound();
        settings.setRecording(false);
        Pause.setVisible(false);
        play.setVisible(true);
        showSaveOrDiscardPopup();
        BaseController.recorder.stopRecording();

    }
    private void showSaveDiscardAlert() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Save Recording");
        alert.setHeaderText("Recording Finished");
        alert.setContentText("Would you like to save your recording?");
        alert.setContentText("Choose an option below:");


        ButtonType saveButton = new ButtonType("Save");
        ButtonType discardButton = new ButtonType("Discard");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);


        alert.getButtonTypes().setAll(saveButton, discardButton, cancelButton);


        alert.showAndWait().ifPresent(response -> {
            if (response == saveButton) {
                // Trigger saving functionality here (e.g., save to a file)
                saveRecordingToFile();
            } else if (response == discardButton) {
                // Discard the recording (e.g., delete the temporary file)
                if (BaseController.recorder != null) {
                    BaseController.recorder.discard();  // <-- Here
                }


            }
        });
    }


    private void showSaveOrDiscardPopup() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Save Recording");
        alert.setHeaderText("Do you want to save the game recording?");
        alert.setContentText("Choose an option below:");


        ButtonType saveButton = new ButtonType("Save");
        ButtonType discardButton = new ButtonType("Discard");
        ButtonType cancelButton = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);


        alert.getButtonTypes().setAll(saveButton, discardButton, cancelButton);


        alert.showAndWait().ifPresent(response -> {
            if (response == saveButton) {
                saveRecordingToFile();
            } else if (response == discardButton) {
                if (BaseController.recorder != null) {
                    BaseController.recorder.discard();  // <-- Here
                }
            }
        });
    }
    private void saveRecordingToFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Recording");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Video Files", "*.mp4", "*.avi"));
        File file = fileChooser.showSaveDialog(play.getScene().getWindow());


        if (file != null) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                for (String line : BaseController.recorder.getActions()) {
                    writer.write(line);
                    writer.newLine();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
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

    @FXML
    public void GridOnPressed(){
        sounds.playButtonSound();
        GridOn.setVisible(false);
        GridOff.setVisible(true);
        settings.setGrid(false);
    }

    @FXML
    public void GridOffPressed(){
        sounds.playButtonSound();
        GridOn.setVisible(true);
        GridOff.setVisible(false);
        settings.setGrid(true);
    }


}
