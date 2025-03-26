package uk.ac.aber.dsc.gp16.System;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import uk.ac.aber.dcs.gp16.System.Card;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import static org.junit.jupiter.api.Assertions.*;


public class CardTests {

    @BeforeEach
    public void setUp() {

    }


        @Test
    void createCardTest() {
        GameSetup gameSetup = new GameSetup();
        Card card = new Card(1, gameSetup);//should be second of clubs? need confirmation
        assertEquals(gameSetup.getCardFrontByID(1), card.returnCardFront());    //asserts cardface set correctly
        assertFalse(card.getFlip()); //asserts default flip status is false
        assertEquals(gameSetup.getCardNameByID(2), card.ShowName()); //asserts card name set correctly

    }

    @Test
    void alternateFlip(){
        GameSetup gameSetup = new GameSetup();
        Card card = new Card(1, gameSetup);
        assertFalse(card.getFlip()); //asserts the card starts at false
        card.alternateFlip(); //flips the card
        assertTrue(card.getFlip()); //asserts the card flip is now true
    }


}
