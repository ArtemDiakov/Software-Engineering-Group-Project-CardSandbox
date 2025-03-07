package uk.ac.aber.dcs.gp16.UI;

import javafx.event.ActionEvent;
import javafx.scene.image.Image;
import javafx.stage.FileChooser;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import java.io.File;

public class SceneController {
    private GameSetup gameSetup;

    public SceneController(GameSetup gameSetup) {
        this.gameSetup = gameSetup;
    }

    public void RestoreCardfaceClicked(ActionEvent e) {
        // Reinitialize the card faces
        gameSetup.resetCardFront();
        System.out.println("uk.ac.aber.dcs.gp16.System.Card faces restored to original images.");
    }

    public void SpecificClicked(ActionEvent e) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a new card face");
        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            Image newCardImage = new Image(file.toURI().toString());

            // Assuming user selects a valid card ID, replace this with an actual method to get ID.
            int cardID = getSelectedCardID();
            gameSetup.setCardFrontByID(cardID, newCardImage);
            System.out.println("Updated card face for ID: " + cardID);
        }
    }

    public void AllClicked(ActionEvent e) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a new card face for all cards");
        File file = fileChooser.showOpenDialog(null);

        if (file != null) {
            Image newCardImage = new Image(file.toURI().toString());
            Image[] newCardFronts = new Image[52 + gameSetup.getCurrentJokers()];

            for (int i = 0; i < newCardFronts.length; i++) {
                newCardFronts[i] = newCardImage;
            }

            gameSetup.setMultipleCardFront(newCardFronts);
            System.out.println("Updated all card faces.");
        }
    }

    private int getSelectedCardID() {
        // This method should be connected to the UI logic to get the selected card ID.
        return 0; // Placeholder for now
    }

    public void CardbackBackClicked(ActionEvent e) {

    }

    public void UploadDesignClicked(ActionEvent e) {
    }

    public void ContinueSliderClicked(ActionEvent e) {
    }

    public void BackSetClicked(ActionEvent e) {
    }

    public void CwDCardDesignClicked(ActionEvent e) {
    }

    public void FrontSetClicked(ActionEvent e) {
    }

    public void CDtoSlideBackClicked(ActionEvent e) {
    }
}
