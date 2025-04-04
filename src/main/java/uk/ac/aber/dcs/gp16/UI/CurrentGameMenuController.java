package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import uk.ac.aber.dcs.gp16.System.CurrentGame;

public class CurrentGameMenuController extends BaseController {

    @FXML
    private ImageView selectMenu;
    @FXML
    private ImageView background;




    @FXML
    private AnchorPane root;

    private CurrentGame currentGame = new CurrentGame();

    @FXML
    public void initialize() {
        background.setImage(BaseController.gameSetup.getBackground());
        currentGame.CurrentGameRender(BaseController.gameSetup, root);
    }

    @FXML
    private void SettingsButtonPressed(){
        sounds.playButtonSound();
        sceneManager.changeScene("SettingsMenu.fxml");
    }


}
