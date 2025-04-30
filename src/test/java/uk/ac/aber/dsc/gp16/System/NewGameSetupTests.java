package uk.ac.aber.dsc.gp16.System;

import javafx.application.Platform;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import static org.junit.jupiter.api.Assertions.*;

public class NewGameSetupTests {
    private GameSetup gameSetup;
    private Stage testStage;

    @BeforeAll
    static void initJFX() {
        // Initialize JavaFX platform once for all tests
        Platform.startup(() -> {});
    }

    @BeforeEach
    void setUp() {
        gameSetup = new GameSetup();

        // Create a real Stage instance for testing
        Platform.runLater(() -> testStage = new Stage());
        waitForJavaFX(); // Ensures JavaFX tasks complete before proceeding
    }

    @Test
    void testGameStartsCorrectly() {
        assertFalse(gameSetup.isGameStarted(), "Game should not be started initially");
        gameSetup.startGame();
        assertTrue(gameSetup.isGameStarted(), "Game should be started after calling startGame");
    }

    @Test
    void testStartGameTwice() {
        gameSetup.startGame();
        assertTrue(gameSetup.isGameStarted(), "Game should be started");
        gameSetup.startGame(); // Ensure game does not reset or start anew
        assertTrue(gameSetup.isGameStarted(), "Game should remain started after second call");
    }

    @Test
    void testDefaultNumberOfDecks() {
        assertEquals(1, gameSetup.getCurrentDecks(), "Default number of decks should be 1");
    }

    @Test
    void testSetMinimumNumberOfDecks() {
        gameSetup.setNumberOfDecks(1);
        assertEquals(1, gameSetup.getCurrentDecks(), "Number of decks should be set to 1");
    }

    @Test
    void testSetValidNumberOfDecks() {
        gameSetup.setNumberOfDecks(2);
        assertEquals(2, gameSetup.getCurrentDecks(), "Number of decks should be set to 2");
    }

    @Test
    void testSetMaximumNumberOfDecks() {
        gameSetup.setNumberOfDecks(4);
        assertEquals(4, gameSetup.getCurrentDecks(), "Number of decks should be set to 4");
    }

    @Test
    void testSetInvalidNumberOfDecks() {
        gameSetup.setNumberOfDecks(5);
        assertNotEquals(5, gameSetup.getCurrentDecks(), "Number of decks should not be set to 5");
    }

    @Test
    void testDefaultNumberOfJokers() {
        assertEquals(0, gameSetup.getCurrentJokers(), "Default number of jokers should be 0");
    }

    @Test
    void testSetMinimumNumberOfJokers() {
        gameSetup.setNumberOfJokers(0);
        assertEquals(0, gameSetup.getCurrentJokers(), "Number of jokers should be set to 0");
    }

    @Test
    void testSetValidNumberOfJokers() {
        gameSetup.setNumberOfJokers(3);
        assertEquals(3, gameSetup.getCurrentJokers(), "Number of jokers should be set to 3");
    }

    @Test
    void testSetMaximumNumberOfJokers() {
        gameSetup.setNumberOfJokers(6);
        assertEquals(6, gameSetup.getCurrentJokers(), "Number of jokers should be set to 6");
    }

    @Test
    void testSetInvalidNumberOfJokers() {
        gameSetup.setNumberOfJokers(7);
        assertNotEquals(7, gameSetup.getCurrentJokers(), "Number of jokers should not be set to 7");
    }

    @Test
    void testSetupWithMultipleDecksAndJokers() {
        gameSetup.setNumberOfDecks(3);
        gameSetup.setNumberOfJokers(2);
        gameSetup.SetupFilledDecksOnCurrentGame();
        assertEquals(3, gameSetup.getCurrentDecks(), "Deck count should be 3");
        assertEquals(2, gameSetup.getCurrentJokers(), "Joker count should be 2 per deck");
    }

    @Test
    void testGetCardNameByValidID() {
        assertEquals("Ace of Hearts", gameSetup.getCardNameByID(0), "Card ID 0 should be Ace of Hearts");
    }

    @Test
    void testGetCardNameByInvalidID() {
        assertEquals("Invalid ID", gameSetup.getCardNameByID(-1), "Negative ID should return Invalid ID");
        assertEquals("Invalid ID", gameSetup.getCardNameByID(100), "Out of range ID should return Invalid ID");
    }

    @Test
    void testGetCardNameByIDAfterAddingJokers() {
        gameSetup.setNumberOfJokers(6);
        gameSetup.SetupFilledDecksOnCurrentGame();
        assertEquals("Red joker", gameSetup.getCardNameByID(52), "Card ID 52 should be a Red Joker");
        assertEquals("Black joker", gameSetup.getCardNameByID(53), "Card ID 53 should be Black Joker");
        assertEquals("Red joker", gameSetup.getCardNameByID(54), "Card ID 54 should be a Red Joker");
        assertEquals("Black joker", gameSetup.getCardNameByID(55), "Card ID 55 should be Black Joker");
        assertEquals("Red joker", gameSetup.getCardNameByID(56), "Card ID 56 should be a Red Joker");
        assertEquals("Black joker", gameSetup.getCardNameByID(57), "Card ID 57 should be Black Joker");
    }

    // Helper method to wait for JavaFX tasks to complete
    private void waitForJavaFX() {
        try {
            Thread.sleep(100); // Adjust the delay as needed
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
