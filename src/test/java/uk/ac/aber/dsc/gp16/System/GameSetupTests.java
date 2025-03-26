package uk.ac.aber.dsc.gp16.System;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class GameSetupTests {
    private GameSetup gameSetup;

    // This will run before each test method to set up new game setup.
    @BeforeEach
    public void setUp() {
        gameSetup = Mockito.mock(GameSetup.class); // Create a spy of GameSetup to mock specific methods
    }

    @Test
    void NameTest(){
        assertEquals("Ace of Hearts", gameSetup.getCardNameByID(0), "Ace of Hearts should be indexed as 0");
        assertEquals("2 of Hearts", gameSetup.getCardNameByID(1), "2 of Hearts should be indexed as 1");
    }

    @Test
    void FailTest(){
        assertEquals("Invalid ID", gameSetup.getCardNameByID(60), "Out of range given. Invalid expected.");
    }

    // US1: Test default number of decks is 1
    @Test
    public void testDefaultDeckCount() {
        assertEquals(1, gameSetup.getCurrentDecks());
    }

    // US1: Test that we can set the number of decks between 1 and 4
    @Test
    public void testSetDeckCountValid() {
        gameSetup.setNumberOfDecks(2);
        System.out.println("Decks after setting to 2: " + gameSetup.getCurrentDecks());
        assertEquals(2, gameSetup.getCurrentDecks());

        gameSetup.setNumberOfDecks(4);
        System.out.println("Decks after setting to 4: " + gameSetup.getCurrentDecks());
        assertEquals(4, gameSetup.getCurrentDecks());
    }


    // US1: Test that trying to set an invalid number of decks throws an error
    @Test
    public void testSetDeckCountInvalid() {
        gameSetup.setNumberOfDecks(0);  // Invalid number
        assertEquals(1, gameSetup.getCurrentDecks()); // Should still be default

        gameSetup.setNumberOfDecks(5);  // Invalid number
        assertEquals(1, gameSetup.getCurrentDecks()); // Should still be default
    }

    // US1: Test that the number of decks cannot be changed after the game has started
    @Test
    public void testChangeDeckCountAfterGameStart() {
        gameSetup.startGame();

        gameSetup.setNumberOfDecks(3);
        assertEquals(1, gameSetup.getCurrentDecks()); // Deck count should not change after game start
    }

    // US1: Test that after game starts, the correct number of decks is initialized
    @Test
    public void testDeckInitializationAfterGameStart() {
        gameSetup.setNumberOfDecks(3);
        gameSetup.setNumberOfJokers(2);  // Example: 2 jokers per deck
        gameSetup.startGame();

        assertEquals(3, gameSetup.getCurrentDecks());
        assertEquals((52 + 2) * 3, gameSetup.getCardNameByID(0).length()); // Verify the total number of cards (52 + 2 jokers) * 3 decks
    }


    // US2: Test default number of jokers is 0
    @Test
    public void testDefaultJokersCount() {
        assertEquals(0, gameSetup.getCurrentJokers());
    }

    // US2: Test that we can set the number of jokers between 0 and 6
    @Test
    public void testSetJokersCountValid() {
        gameSetup.setNumberOfJokers(0);
        assertEquals(0, gameSetup.getCurrentJokers());

        gameSetup.setNumberOfJokers(6);
        assertEquals(6, gameSetup.getCurrentJokers());
    }

    // US2: Test that trying to set an invalid number of jokers throws an error
    @Test
    public void testSetJokersCountInvalid() {
        gameSetup.setNumberOfJokers(-1);  // Invalid number
        assertEquals(0, gameSetup.getCurrentJokers()); // Should still be default

        gameSetup.setNumberOfJokers(7);  // Invalid number
        assertEquals(0, gameSetup.getCurrentJokers()); // Should still be default
    }

    // US2: Test that the number of jokers cannot be changed after the game has started
    @Test
    public void testChangeJokersCountAfterGameStart() {
        gameSetup.startGame();

        gameSetup.setNumberOfJokers(3);
        assertEquals(0, gameSetup.getCurrentJokers()); // Jokers count should not change after game start
    }

    // US2: Test that when the game starts, the correct number of jokers are included in each deck
    @Test
    public void testJokersInitializationAfterGameStart() {
        gameSetup.setNumberOfDecks(2);
        gameSetup.setNumberOfJokers(4);
        gameSetup.startGame();

        assertEquals(4, gameSetup.getCurrentJokers());
        // Test that jokers are included in the deck and placed in the correct position
        assertEquals("Red joker", gameSetup.getCardNameByID(104)); // First joker position
        assertEquals("Black joker", gameSetup.getCardNameByID(105)); // Second joker position
    }
}
