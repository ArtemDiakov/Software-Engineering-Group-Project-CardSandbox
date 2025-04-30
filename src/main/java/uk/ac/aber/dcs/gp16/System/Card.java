package uk.ac.aber.dcs.gp16.System;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import java.util.Date;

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

    // Date object for Reveal (DS9)
    private Date pressed = new Date();


    public Card(int uniqueID_Passed, GameSetup gameSetup) {
        this.ID = uniqueID_Passed;
        this.cardName = gameSetup.getCardNameByID(uniqueID_Passed);

        this.cardFront = gameSetup.getCardFrontByID(uniqueID_Passed);    // Just removed atm you should do this
        this.cardBack = gameSetup.getCardsBack();

    }

    public void printCardBack(){
        System.out.println(cardBack);
    }
    public Image returnCardFront(){return cardFront;}

    public String ShowName(){
        return cardName;
    }

    public void setTime(long time) { //sets the time for pressed
        pressed.setTime(time);
    }
    public long getTime() { //gets the time for pressed
        return pressed.getTime();
    }

    public void flipCard() {isFaceShowingUp = !isFaceShowingUp;}
    public void faceCardUp() {isFaceShowingUp = true;}
    public void faceCardDown() {isFaceShowingUp = false;}
    public boolean getFlip() {return isFaceShowingUp;}

    public Image getCardBack() {
        return cardBack;
    }

    public void setCardBack(Image cardBack) {
        this.cardBack = cardBack;
    }

    public Image getCardFront() {
        return cardFront;
    }

    public void setCardFront(Image cardFront) {
        this.cardFront = cardFront;
    }

    public Image returnFacingImageOfCard(){
        if (isFaceShowingUp) {
            return cardFront;
        } else {
            return cardBack;
        }
    }

// TODO
    // Reveal
    // Add rotate to the cards
    // Flip



    private ImageView cardImageView; // Declare a field to store the ImageView reference
    // We use this to avoid redrawing all

    public void drawCard(double posX, double posY, GameSetup gameSetup, AnchorPane root) {
        System.out.println("Card Name: " + cardName);



    }

    public String getCardName() {
        return cardName;
    }
}




        /*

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

            cardImageView.setOnMousePressed(event -> { // MousePressed event for reveal
                if (!isFaceShowingUp) { // Shouldn't set the time with an already shown card
                    cardImageView.setImage(this.cardFront);
                    setTime(System.currentTimeMillis());
                    isFaceShowingUp = true;
                }
                else  {
                    cardImageView.setImage(this.cardBack); //flips an already shown card back
                    isFaceShowingUp = false;
                }
                System.out.println("Card pressed!");
            });
            cardImageView.setOnMouseReleased(event -> { // will only flip a card back if the card is being pressed
                if (isFaceShowingUp && getTime()+1000>System.currentTimeMillis()) { //if the mouse was held down longer than a second
                    cardImageView.setImage(this.cardBack);
                    isFaceShowingUp = false;
                }
                System.out.println("Card Released!");
            });


            // Add the ImageView to the root container
            root.getChildren().add(cardImageView);
        } else {
            // If the ImageView already exists, just update the image
            cardImageView.setImage(image);
        }


         */

