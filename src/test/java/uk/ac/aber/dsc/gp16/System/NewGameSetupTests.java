package uk.ac.aber.dsc.gp16.System;

import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import static org.junit.jupiter.api.Assertions.*;
import javafx.stage.Stage;
import org.mockito.Mockito;
import static org.mockito.Mockito.*;

public class NewGameSetupTests {
    private GameSetup gameSetup;
    private static Stage mockStage;

    @BeforeEach
    void setUp() {
        gameSetup = new GameSetup();
        mockStage = mock(Stage.class);
    }

    @BeforeAll
    static void initJFX() {
        Platform.startup(() -> {
            mockStage = Mockito.mock(Stage.class);
        });
    }

    // US1: Ensure that the game does not start automatically
    @Test
    void testGameStartsCorrectly() {
        assertFalse(gameSetup.isGameStarted(), "Game should not be started initially");
        gameSetup.startGame();
        assertTrue(gameSetup.isGameStarted(), "Game should be started after calling startGame");
    }

    // US1: Prevent starting the game twice
    @Test
    void testStartGameTwice() {
        gameSetup.startGame();
        assertTrue(gameSetup.isGameStarted(), "Game should be started");
        gameSetup.startGame(); // Should not reset game
        assertTrue(gameSetup.isGameStarted(), "Game should remain started after second call");
    }

    // US1: Default number of decks should be 1 if not specified
    @Test
    void testDefaultNumberOfDecks() {
        assertEquals(1, gameSetup.getCurrentDecks(), "Default number of decks should be 1");
    }

    // US1: Set minimum valid number of decks (1 deck)
    @Test
    void testSetMinimumNumberOfDecks() {
        gameSetup.setNumberOfDecks(1);
        assertEquals(1, gameSetup.getCurrentDecks(), "Number of decks should be set to 1");
    }

    // US1: Set a valid number of decks (within allowed range)
    @Test
    void testSetValidNumberOfDecks() {
        gameSetup.setNumberOfDecks(2);
        assertEquals(2, gameSetup.getCurrentDecks(), "Number of decks should be set to 2");
    }

    // US1: Set maximum allowed number of decks (4 decks)
    @Test
    void testSetMaximumNumberOfDecks() {
        gameSetup.setNumberOfDecks(4);
        assertEquals(4, gameSetup.getCurrentDecks(), "Number of decks should be set to 4");
    }

    // US1: Prevent setting an invalid number of decks (greater than 4)
    @Test
    void testSetInvalidNumberOfDecks() {
        gameSetup.setNumberOfDecks(5);
        assertNotEquals(5, gameSetup.getCurrentDecks(), "Number of decks should not be set to 5");
    }

    // US2: Default number of jokers should be 0 if not specified
    @Test
    void testDefaultNumberOfJokers() {
        assertEquals(0, gameSetup.getCurrentJokers(), "Default number of jokers should be 0");
    }

    // US2: Set minimum valid number of jokers (0 jokers)
    @Test
    void testSetMinimumNumberOfJokers() {
        gameSetup.setNumberOfJokers(0);
        assertEquals(0, gameSetup.getCurrentJokers(), "Number of jokers should be set to 0");
    }

    // US2: Set a valid number of jokers (within allowed range)
    @Test
    void testSetValidNumberOfJokers() {
        gameSetup.setNumberOfJokers(3);
        assertEquals(3, gameSetup.getCurrentJokers(), "Number of jokers should be set to 3");
    }

    // US2: Set maximum allowed number of jokers (6 jokers)
    @Test
    void testSetMaximumNumberOfJokers() {
        gameSetup.setNumberOfJokers(6);
        assertEquals(6, gameSetup.getCurrentJokers(), "Number of jokers should be set to 6");
    }

    // US2: Prevent setting an invalid number of jokers (greater than 6)
    @Test
    void testSetInvalidNumberOfJokers() {
        gameSetup.setNumberOfJokers(7);
        assertNotEquals(7, gameSetup.getCurrentJokers(), "Number of jokers should not be set to 7");
    }

    // US1 & US2: Validate that multiple decks and jokers are correctly configured
    @Test
    void testSetupWithMultipleDecksAndJokers() {
        gameSetup.setNumberOfDecks(3);
        gameSetup.setNumberOfJokers(2);
        gameSetup.SetupFilledDecksOnCurrentGame();
        assertEquals(3, gameSetup.getCurrentDecks(), "Deck count should be 3");
        assertEquals(2, gameSetup.getCurrentJokers(), "Joker count should be 2 per deck");
    }

    // US1: Check if a valid card name is retrieved by a valid ID
    @Test
    void testGetCardNameByValidID() {
        assertEquals("Ace of Hearts", gameSetup.getCardNameByID(0), "Card ID 0 should be Ace of Hearts");
    }

    // US1: Handle invalid card IDs
    @Test
    void testGetCardNameByInvalidID() {
        assertEquals("Invalid ID", gameSetup.getCardNameByID(-1), "Negative ID should return Invalid ID");
        assertEquals("Invalid ID", gameSetup.getCardNameByID(100), "Out of range ID should return Invalid ID");
    }

    // US2: Verify that jokers are correctly added and retrieved by ID after setup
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


}
