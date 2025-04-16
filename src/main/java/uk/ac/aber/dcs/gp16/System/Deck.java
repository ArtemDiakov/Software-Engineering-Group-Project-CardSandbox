package uk.ac.aber.dcs.gp16.System;

import javafx.fxml.FXMLLoader;
import javafx.scene.Group;
import javafx.scene.layout.AnchorPane;
import uk.ac.aber.dcs.gp16.UI.DeckGroupController;

import java.io.IOException;
import java.net.URL;
import java.util.*;

public class Deck {
    private List<Card> Cards; // List to store the cards in the deck
    private int positionX;
    private int positionY;

    private Timer RevealTimer = new Timer();

    private Date RevealDate = new Date();
    public void setTime(long time) { //sets the time for pressed
        RevealDate.setTime(time);
    }
    public long getTime() { //gets the time for pressed
        return RevealDate.getTime();
    }


    public Deck(int positionX_Passed, int positionY_Passed){
        this.Cards = new ArrayList<>();
        this.positionX = positionX_Passed;
        this.positionY = positionY_Passed;

    }

    public void addCard(GameSetup gameSetup, int cardIteration) {
        Cards.add(new Card(cardIteration, gameSetup));  // Add the card with its ID and game setup
        // Uses the card cardIteration because we want to be able to set a card by ID, in this example using the Decks size would work but later on it would lead to problems.
        // NOTE Could shuffle every time when a new card is added

        // Display the decks top card each time new card is added


    }


    public Card getTopCard() {
        return Cards.getLast();     // NOTE someone should test this stuff works correctly should be in the right order for in and out throughout the code
    }

    public void removeTopCard() {
        Cards.removeLast();
    }

    public Card getBottomCard() {
        return Cards.getFirst();     // NOTE someone should test this stuff works correctly should be in the right order for in and out throughout the code
    }

    public List<Card> getCards() {
        return Cards;
    }

    public void addCardAtIndex(Card card, int index) {
        Cards.add(index, card); // cards is your ArrayList<Card>
    }

    public void drawTopCard(GameSetup gameSetup, AnchorPane root) {
        Card topCard = getTopCard();
        topCard.drawCard(this.positionX, this.positionY, gameSetup, root);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/DeckGroup.fxml"));
            AnchorPane deckVisual = loader.load();

            // Get the controller and inject this Deck
            DeckGroupController controller = loader.getController();
            controller.setDeck(this); // ✅ now the controller knows which Deck it belongs to

            // Position the group
            deckVisual.setLayoutX(this.positionX);
            deckVisual.setLayoutY(this.positionY);

            root.getChildren().add(deckVisual);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }




    /*
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/DeckGroup.fxml"));
            AnchorPane deckVisual = loader.load();

            deckVisual.setLayoutX(this.positionX);
            deckVisual.setLayoutY(this.positionY);
            root.getChildren().add(deckVisual);
 */



    //TODO
    //Remove card
    // If a card is removed and a deck is empty delete deck


    public void shuffle() {         //  Nice info : Uses Fisher-Yates shuffle, which runs in O(n)
        Collections.shuffle(Cards);
        System.out.println("Deck shuffled!");
    }

    public void printDeck() {
        for (Card card : Cards) {
            System.out.println(card.ShowName());
        }
    }

    public void flipDeck(){
        for (Card card : Cards)
        {
            card.alternateFlip();
        }
    }



    public void revealDeck(){
        flipDeck(); //flips the deck to reveal
        RevealTimer.schedule(new TimerTask() { //sets a timertask to flip the deck back over after 5 seconds have passed
            @Override
            public void run() {
                flipDeck();
            }
        }, 5000);
    }




}
