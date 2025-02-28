import java.awt.*;

public class Card {
    // Passed in
    private int uniqueID;

    // Default
    private int rotation = 0;
    private boolean isFaceShowingUp = false;

    // Gained from uniqueID
    private String cardName;
    private Image cardFront;
    private Image cardBack;

    public Card(int uniqueID_Passed, GameSetup gameSetup) {
        this.uniqueID = uniqueID_Passed;
        this.cardName = gameSetup.getCardNameByUID(uniqueID_Passed);

        //this.cardFront = gameSetup.getCardFrontByUID(uniqueID_Passed);    // Just removed atm you should do this
        // Also back
    }


    public void ShowName(){
        System.out.println(cardName);
    }

    // TODO
    // Reveal
    // Add rotate to the cards
    // Flip


}
