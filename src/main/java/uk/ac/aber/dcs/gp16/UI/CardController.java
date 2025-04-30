package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CardController extends BaseController {

    @FXML
    private ImageView cardRoot;

    public void initialize(){
        cardRoot.setImage(BaseController.gameSetup.getCardsBack());
    }

    public void setCardImage(String imagePath) {
        try {
            Image img = new Image(getClass().getResourceAsStream(imagePath));
            cardRoot.setImage(img);
        } catch (Exception e) {
            System.out.println("Failed to load image at: " + imagePath);
            e.printStackTrace();
        }
    }
}
