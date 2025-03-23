package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.Image;

import java.io.File;

public class PresetMenuController extends BaseController {

    @FXML
    private void ExitClicked(){
        sceneManager.changeScene("CardDesignsMenu.fxml");
    }
    @FXML
    private void Preset1Clicked(){
        BaseController.gameSetup.setMultipleCardFront(new File("src/main/resources/ASSETS/GoldFantasyFront"));

        BaseController.gameSetup.setCardsBack(new Image(
                getClass().getClassLoader().getResource("ASSETS/Gold Fantasy Preset.Back/back_black_design_02.png").toExternalForm()
        ));
    }
    @FXML
    private void Preset2Clicked(){
        BaseController.gameSetup.setMultipleCardFront(new File("src/main/resources/ASSETS/Pixel Fantasy Front"));
        BaseController.gameSetup.setCardsBack(new Image(
                getClass().getClassLoader().getResource("ASSETS/Pixel Fantasy Back/card-back1.png").toExternalForm()
        ));
    }
    @FXML
    private void Preset3Clicked(){}
    @FXML
    private void Preset4Clicked(){}

}
