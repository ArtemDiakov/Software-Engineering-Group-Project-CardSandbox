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
        gameSetup.startGame(); // Should not reset game
        assertTrue(gameSetup.isGameStarted(), "Game should remain started after second call");
    }

    @Test
    void testSetValidNumberOfDecks() {
        gameSetup.setNumberOfDecks(2);
        assertEquals(2, gameSetup.getCurrentDecks(), "Number of decks should be set to 2");
    }

    @Test
    void testSetInvalidNumberOfDecks() {
        gameSetup.setNumberOfDecks(5);
        assertNotEquals(5, gameSetup.getCurrentDecks(), "Number of decks should not be set to 5");
    }

    @Test
    void testSetValidNumberOfJokers() {
        gameSetup.setNumberOfJokers(3);
        assertEquals(3, gameSetup.getCurrentJokers(), "Number of jokers should be set to 3");
    }

    @Test
    void testSetInvalidNumberOfJokers() {
        gameSetup.setNumberOfJokers(7);
        assertNotEquals(7, gameSetup.getCurrentJokers(), "Number of jokers should not be set to 7");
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
}
