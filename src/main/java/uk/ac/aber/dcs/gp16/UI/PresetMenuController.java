package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.File;

public class PresetMenuController extends BaseController {
    @FXML
    private ImageView Background;
    public void initialize() {
        Background.setImage(BaseController.gameSetup.getBackground());
    }
    @FXML
    private void ExitClicked(){
        sounds.playButtonSound();
        sceneManager.changeScene("CardDesignsMenu.fxml");
    }
    @FXML
    private void Preset1Clicked(){
        BaseController.gameSetup.preset = 0;
        sounds.playButtonSound();
        BaseController.gameSetup.setMultipleCardFront(new File("src/main/resources/ASSETS/GoldFantasyFront"));

        BaseController.gameSetup.setCardsBack(new Image(
                getClass().getClassLoader().getResource("ASSETS/Gold Fantasy Preset.Back/back_black_design_02.png").toExternalForm()
        ));
    }
    @FXML
    private void Preset2Clicked(){
        BaseController.gameSetup.preset = 1;
        sounds.playButtonSound();
        BaseController.gameSetup.setMultipleCardFront(new File("src/main/resources/ASSETS/Pixel Fantasy Front"));
        BaseController.gameSetup.setCardsBack(new Image(
                getClass().getClassLoader().getResource("ASSETS/Pixel Fantasy Back/card-back1.png").toExternalForm()
        ));
    }
    @FXML
    private void Preset3Clicked(){
        BaseController.gameSetup.preset = 2;
        sounds.playButtonSound();
        BaseController.gameSetup.setMultipleCardFront(new File("src/main/resources/ASSETS/Playing Cards Pixelart Front"));
        BaseController.gameSetup.setCardsBack(new Image(getClass().getClassLoader().getResource("ASSETS/Playing Cards Pixelart Back/Card Back 3.png").toExternalForm()));
    }
    @FXML
    private void Preset4Clicked(){
        BaseController.gameSetup.preset = 3;
        sounds.playButtonSound();
        BaseController.gameSetup.setMultipleCardFront(new File("src/main/resources/ASSETS/Hand Drawn Cards Front"));
        BaseController.gameSetup.setCardsBack(new Image(getClass().getClassLoader().getResource("ASSETS/Hard Drawn Cards Back/Back Blue.png").toExternalForm()));
    }

}
