package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import uk.ac.aber.dcs.gp16.System.Application;

public class CardDesignsMenuController extends BaseController {
    @FXML
    private ImageView CardBackDisplay;
    @FXML
    public void initialize() {
        CardBackDisplay.setImage(BaseController.gameSetup.getCardsBack());
    }
    @FXML
    public void BackSettingsClicked(){
        sceneManager.changeScene("BackDesignMenu.fxml");
    }
}