import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class GameSetup {
    private int minJokers = 0;
    private int maxJokers = 6;
    private int currentJokers = 3;

    private int minDecks = 1;
    private int maxDecks = 4;
    private int currentDecks = 1;


    private Image[] cardsFront;
    private Image cardsBack;

    // Using a map for ID because it's faster for lookups and easy to maintain.
    // The card ID is the identification for cards, for example all Ace of Hearts have an ID of 1
    // We use the ID because it makes it easy to maintain cards as we can apply OOP principles easily
    private Map<Integer, Image> cardFrontByID_MAP = new HashMap<>();
    private Map<Integer, String> cardNameByID_MAP = new HashMap<>();


    public GameSetup() {
        cardsFront = new Image[52 + maxJokers];
        cardsBack = null;

        initializeCards();  // Set up the cards and the names at the start
    }

    private void initializeCards() {
        String[] cardNames = new String[] { // These card names will never change.
                "Ace of Hearts", "2 of Hearts", "3 of Hearts", "4 of Hearts", "5 of Hearts", "6 of Hearts", "7 of Hearts", "8 of Hearts", "9 of Hearts", "10 of Hearts", "Jack of Hearts", "Queen of Hearts", "King of Hearts",
                "Ace of Diamonds", "2 of Diamonds", "3 of Diamonds", "4 of Diamonds", "5 of Diamonds", "6 of Diamonds", "7 of Diamonds", "8 of Diamonds", "9 of Diamonds", "10 of Diamonds", "Jack of Diamonds", "Queen of Diamonds", "King of Diamonds",
                "Ace of Clubs", "2 of Clubs", "3 of Clubs", "4 of Clubs", "5 of Clubs", "6 of Clubs", "7 of Clubs", "8 of Clubs", "9 of Clubs", "10 of Clubs", "Jack of Clubs", "Queen of Clubs", "King of Clubs",
                "Ace of Spades", "2 of Spades", "3 of Spades", "4 of Spades", "5 of Spades", "6 of Spades", "7 of Spades", "8 of Spades", "9 of Spades", "10 of Spades", "Jack of Spades", "Queen of Spades", "King of Spades",
                "Red joker", "Black joker", "Red joker", "Black joker", "Red joker", "Black joker"  // The 6 jokers at the bottom
        };


        for (int i = 0; i < cardNames.length; i++) {
            //Initialize Names
            cardNameByID_MAP.put(i, cardNames[i]);
            //Initialize Images
            try {
                BufferedImage img = ImageIO.read(new File("dev/Cards/" + cardNames[i] + ".png"));
                cardFrontByID_MAP.put(i, img);
            } catch (IOException e) {
                System.out.println("Failed to find card");
                System.out.println(cardNames[i]);
                e.printStackTrace();
            }
        }
    }


    public void InitializeCardsRemote()
    {
        initializeCards();
    }



    public String getCardNameByID(int ID) {
        String cardName = cardNameByID_MAP.getOrDefault(ID, null);
        // Get the card name
        if (cardName == null) {
            System.out.println("Invalid ID: " + ID);  // Print the ID if it's invalid
            return "Invalid ID, this is due to the input not being within the range. Note this would most likely be from the game being setup multiple times";
        }
        return cardName;
    }

    public Image getCardFrontByID(int ID) {
        Image cardFront = cardFrontByID_MAP.getOrDefault(ID, null);
        if (cardFront == null) {
            System.out.println("Invalid ID for card front: " + ID);  // Print the ID if it's invalid
            return null;
        }
        return cardFront;
    }
    public void setCardsBack(Image cardBack) {
        cardsBack = cardBack;
    }
    public void setCardFrontByID(int ID, Image cardFront) {
        cardFrontByID_MAP.put(ID, cardFront);
    }
    public void setMultipleCardFront(Image[] cardFronts) {
        for (int i = 0; i < cardFronts.length; i++) {
            cardFrontByID_MAP.put(i, cardFronts[i]);
        }
    }

    public int getCurrentDecks(){
        return currentDecks;
    }
    public int getCurrentJokers(){
        return currentJokers;
    }

    // TODO         // Thomas
    // Create slider for currentJokers and currentDecks (use the custom slider)

}