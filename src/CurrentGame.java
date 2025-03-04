import java.util.ArrayList;
import java.util.List;

public class CurrentGame {
    private List<Deck> Decks; // List to store the decks in the current game

    public CurrentGame(GameSetup gameSetup) {
        Decks = new ArrayList<>();

        // Create the amount of decks that have been passed from gameSetup.
        for (int iterationOfCurrentDecks = 0; iterationOfCurrentDecks < gameSetup.getCurrentDecks(); iterationOfCurrentDecks++) {
            //TODO Need to calculate where to place the decks depending on how many decks exist this will be done with an array most likely
            // IE positionsForCards = {0}, {-5, 5}, {-10, 0, -10} and so on
            Deck deck = new Deck(0,0);  // Create a new deck
            Decks.add(deck);  // Add the deck to the list of decks inside the current game


            for (int cardIteration = 0; cardIteration < 52 + gameSetup.getCurrentJokers(); cardIteration++) {   // 52 + jokers
                //System.out.println(gameSetup.getCardNameByID(cardIteration));
                deck.addCard(gameSetup, cardIteration);
            }

        }


        System.out.println("Cards in the first deck:");
        //Decks.get(0).shuffle(); // NOTE this shows that we can shuffle a deck
        Decks.get(0).printDeck();  // Print all cards in the first deck
    }

}
