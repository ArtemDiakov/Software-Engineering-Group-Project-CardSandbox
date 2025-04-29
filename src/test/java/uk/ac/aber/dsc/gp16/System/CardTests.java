package uk.ac.aber.dsc.gp16.System;

import javafx.application.Platform;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.aber.dcs.gp16.System.Card;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import static org.junit.jupiter.api.Assertions.*;

public class CardTests {

    private GameSetup gameSetup;

    @BeforeAll
    public static void initJavaFX() {
        // Initialize the JavaFX platform once for all tests
        Platform.startup(() -> {});
    }

    @BeforeEach
    public void setUp() {
        // Use a blocking method to ensure `gameSetup` is fully initialized
        gameSetup = new GameSetup();
    }

    @Test
    void createCardTest() {
        Card card = new Card(1, gameSetup); // Should represent "Second of Clubs"

        // Assert card face is set correctly
        assertEquals(gameSetup.getCardFrontByID(1), card.returnCardFront(), "Card face should match the ID");

        // Assert default flip status is false
        assertFalse(card.getFlip(), "Card flip status should be false by default");

        // Assert card name is set correctly
        assertEquals(gameSetup.getCardNameByID(1), card.ShowName(), "Card name should match the ID");
    }

    @Test
    void alternateFlip() {
        Card card = new Card(1, gameSetup);

        // Assert card starts with flip status false
        assertFalse(card.getFlip(), "Card flip status should be false initially");

        // Alternate flip status
        card.alternateFlip();

        // Assert card flip status is now true
        assertTrue(card.getFlip(), "Card flip status should be true after alternateFlip");
    }

    // Helper method to ensure synchronous initialization of GameSetup
    private GameSetup initializeGameSetup() {
        final GameSetup[] setup = new GameSetup[1];
        Platform.runLater(() -> setup[0] = new GameSetup());
        waitForJavaFX(); // Ensure JavaFX tasks complete before returning
        return setup[0];
    }

    // Helper method to wait for JavaFX tasks to complete
    private void waitForJavaFX() {
        try {
            Thread.sleep(100); // Adjust the delay as needed for JavaFX tasks
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
