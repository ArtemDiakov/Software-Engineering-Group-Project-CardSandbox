package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

public class CardController extends BaseController {

    @FXML
    private ImageView cardRoot;

    private boolean isSelected = false;

    public void initialize() {
        cardRoot.setImage(BaseController.gameSetup.getCardsBack());

        // Mouse entered
        cardRoot.setOnMouseEntered(event -> {
            if (!isSelected) {
                cardRoot.setTranslateY(-10); // Raise the card
            }
        });

        // Mouse exited
        cardRoot.setOnMouseExited(event -> {
            if (!isSelected) {
                cardRoot.setTranslateY(0); // Reset position
            }
        });

        // Mouse clicked
        cardRoot.setOnMouseClicked(this::handleCardClick);
    }

    private void handleCardClick(MouseEvent event) {
        isSelected = !isSelected;

        if (isSelected) {
            cardRoot.setTranslateY(-10);
        } else {
            cardRoot.setTranslateY(0);
        }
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

    public boolean isSelected() {
        return isSelected;
    }
}
