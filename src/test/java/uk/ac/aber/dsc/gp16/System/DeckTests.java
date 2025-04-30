package uk.ac.aber.dsc.gp16.System;

import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.aber.dcs.gp16.System.Card;
import uk.ac.aber.dcs.gp16.System.Deck;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import static org.junit.jupiter.api.Assertions.*;

public class DeckTests {

    private GameSetup gameSetup;
    private Deck deck;

    @BeforeAll
    public static void initJavaFX() {
        // Initialize JavaFX platform once for all tests
        Platform.startup(() -> {});
    }

    @BeforeEach
    public void setUp() {
        gameSetup = new GameSetup(); // Ensure GameSetup initialization after JavaFX startup
        deck = new Deck(1, 1);       // Initialize a new Deck for every test
    }

//    @Test
//    void createDeckTest() {
//        deck.addCard(gameSetup, 1);
//        deck.addCard(gameSetup, 2);
//        deck.addCard(gameSetup, 3);
//
//        // Ensure the top card matches the last card added
//        Card expectedCard = new Card(3, gameSetup);
//        assertEquals(expectedCard, deck.getTopCard(), "Top card should match the last card added");
//    }

    @Test
    void flipDeckTest() {
        deck.addCard(gameSetup, 1);
        deck.addCard(gameSetup, 2);
        deck.addCard(gameSetup, 3);

        deck.flipDeck();

        // Validate all cards are flipped
        for (Card card : deck.getCards()) {
            assertTrue(card.getFlip(), "All cards should be flipped");
        }
    }

    @Test
    void revealDeckTest() throws InterruptedException {
        deck.addCard(gameSetup, 1);
        deck.addCard(gameSetup, 2);
        deck.addCard(gameSetup, 3);

        deck.revealDeck();

        // Ensure the top card is flipped initially
        assertTrue(deck.getTopCard().getFlip(), "Top card should be flipped immediately after reveal");

        // Wait for the reveal animation to complete
        Thread.sleep(5500);

        // Ensure the top card is no longer flipped
        assertFalse(deck.getTopCard().getFlip(), "Top card should not be flipped after the animation completes");
    }

    // Helper method to ensure JavaFX tasks complete
    private void waitForJavaFX() {
        try {
            Thread.sleep(100); // Adjust the delay as needed
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
