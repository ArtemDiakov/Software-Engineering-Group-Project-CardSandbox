package uk.ac.aber.dsc.gp16.System;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.ac.aber.dcs.gp16.System.Card;
import uk.ac.aber.dcs.gp16.System.Deck;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import static org.junit.jupiter.api.Assertions.*;

public class DeckTests {


    @BeforeEach
    public void setUp() {

    }

    @Test
    void createDeckTest() {
        GameSetup gameSetup = new GameSetup();
        Deck deck = new Deck(1,1);
        deck.addCard(gameSetup, 1);
        deck.addCard(gameSetup, 2);
        deck.addCard(gameSetup, 3);
        Card card = new Card(3, gameSetup);
        assertEquals(card, deck.getTopCard());

    }

    @Test
    void FlipDeckTest() {
        GameSetup gameSetup = new GameSetup();
        Deck deck = new Deck(1,1);
        deck.addCard(gameSetup, 1);
        deck.addCard(gameSetup, 2);
        deck.addCard(gameSetup, 3);
        deck.flipDeck();
        for (Card card : deck.getCards())
        {
            assertTrue(card.getFlip());
        }
    }

    @Test
    void RevealDeckTest() throws InterruptedException {
        GameSetup gameSetup = new GameSetup();
        Deck deck = new Deck(1,1);
        deck.addCard(gameSetup, 1);
        deck.addCard(gameSetup, 2);
        deck.addCard(gameSetup, 3);
        deck.revealDeck();

        assertTrue(deck.getTopCard().getFlip());
        wait(5500);
        assertFalse(deck.getTopCard().getFlip());

    }
}
