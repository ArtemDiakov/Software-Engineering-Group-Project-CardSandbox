import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private List<Card> Cards; // List to store the cards in the deck
    private int positionX;
    private int positionY;

    public Deck(int positionX_Passed, int positionY_Passed){
        this.Cards = new ArrayList<>();
        this.positionX = positionX_Passed;
        this.positionY = positionY_Passed;
    }

    public void addCard(GameSetup gameSetup) {
        Cards.add(new Card(Cards.size(), gameSetup));  // Add the card with its UID and game setup
        // NOTE Could shuffle every time when a new card is added
    }

    //TODO      // Kasper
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
