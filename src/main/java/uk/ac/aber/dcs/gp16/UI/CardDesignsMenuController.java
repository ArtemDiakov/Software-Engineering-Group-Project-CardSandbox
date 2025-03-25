package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import uk.ac.aber.dcs.gp16.System.Application;

public class CardDesignsMenuController extends BaseController {
    @FXML
    private ImageView CardBackDisplay;
    @FXML
    private ImageView TwoClubFrontDisplay;
    @FXML
    private ImageView Background;
    @FXML
    public void initialize() {
        Background.setImage(BaseController.gameSetup.getBackground());
        CardBackDisplay.setImage(BaseController.gameSetup.getCardsBack());
        Image testImage = BaseController.gameSetup.getCardFrontByID(27);
        if (testImage != null) {
            System.out.println("Card front image is loaded successfully.");
            TwoClubFrontDisplay.setImage(testImage);
        } else {
            System.out.println("Card front image is null.");
        }


    }
    @FXML
    public void BackSettingsClicked(){
        sceneManager.changeScene("BackDesignMenu.fxml");
    }

    @FXML
    public void FrontSettingsClicked(){
        sceneManager.changeScene("FrontDesignMenu.fxml");
    }
    @FXML
    public void ExitPressed(){
        sceneManager.changeScene("JokerMenu.fxml");
    }
    @FXML
    public void ContinueClicked(){
        sceneManager.changeScene("BackgroundMenu.fxml");
    }
    @FXML
    public void PresetClicked(){
        sceneManager.changeScene("PresetMenu.fxml");
    }
}