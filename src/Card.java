import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.awt.*;
import java.io.File;

public class Card {
    // Passed in
    private int ID;

    // Default
    private int rotation = 0;
    private boolean isFaceShowingUp = false;

    // Gained from uniqueID
    private String cardName;
    private javafx.scene.image.Image cardFront;
    private javafx.scene.image.Image cardBack;

    public Card(int uniqueID_Passed, GameSetup gameSetup) {
        this.ID = uniqueID_Passed;
        this.cardName = gameSetup.getCardNameByID(uniqueID_Passed);

        this.cardFront = gameSetup.getCardFrontByID(uniqueID_Passed);    // Just removed atm you should do this
        this.cardBack = gameSetup.getCardsBack();

    }

    public void printCardBack(){
        System.out.println(cardBack);
    }

    public void ShowName(){
        System.out.println(cardName);
    }

    // TODO
    // Reveal
    // Add rotate to the cards
    // Flip



    private ImageView cardImageView; // Declare a field to store the ImageView reference
    // We use this to avoid redrawing all

    public void drawCard(int posX, int posY, GameSetup gameSetup, StackPane root) {
        System.out.println("Card Name: " + cardName);

        javafx.scene.image.Image image;
        if (isFaceShowingUp) {
            image = this.cardFront;  // Use the front of the card if it's facing up
        } else {
            image = this.cardBack;   // Use the back of the card if it's facing down
        }

        if (cardImageView == null) {
            cardImageView = new ImageView(image);
            cardImageView.setFitWidth(100);  // Set the size
            cardImageView.setFitHeight(120);

            // Set position of the card on the StackPane
            cardImageView.setX(posX);
            cardImageView.setY(posY);




            // Mouse click event to toggle isFaceShowingUp and redraw the card (NOTE I JUST DID THIS FOR NOW BECAUSE I WONT FINISH DS1.08 this just flips)
            cardImageView.setOnMouseClicked(event -> {
                isFaceShowingUp = !isFaceShowingUp;

                // Update the image of the existing ImageView based on the new state
                if (isFaceShowingUp) {
                    cardImageView.setImage(this.cardFront);
                } else {
                    cardImageView.setImage(this.cardBack);
                }

                System.out.println("Card clicked!");
            });


            // Add the ImageView to the root container
            root.getChildren().add(cardImageView);
        } else {
            // If the ImageView already exists, just update the image
            cardImageView.setImage(image);
        }
    }




}
