import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Card> Cards; // List to store the cards in the deck
    private int positionX;
    private int positionY;

    public Deck(int positionX_Passed, int positionY_Passed, StackPane root){
        this.Cards = new ArrayList<>();
        this.positionX = positionX_Passed;
        this.positionY = positionY_Passed;
    }

    public void addCard(GameSetup gameSetup, int cardIteration) {
        Cards.add(new Card(cardIteration, gameSetup));  // Add the card with its ID and game setup
        // Uses the card cardIteration because we want to be able to set a card by ID, in this example using the Decks size would work but later on it would lead to problems.
        // NOTE Could shuffle every time when a new card is added
    }


    public Card getTopCard() {
        return Cards.getLast();     // NOTE someone should test this stuff works correctly should be in the right order for in and out throughout the code
    }


    public void drawTopCard(GameSetup gameSetup, StackPane root) {
        Card topCard = getTopCard();
        topCard.drawCard(this.positionX, this.positionY, gameSetup, root);
    }



    //TODO
    //Remove card
    // If a card is removed and a deck is empty delete deck


    public void shuffle() {         //  Nice info : Uses Fisher-Yates shuffle, which runs in O(n)
        Collections.shuffle(Cards);
        System.out.println("Deck shuffled!");
    }

    public void printDeck() {
        for (Card card : Cards) {
            card.ShowName();
        }
    }


}
