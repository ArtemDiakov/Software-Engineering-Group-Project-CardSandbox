import javafx.scene.image.Image;
import java.io.File;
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

    private Map<Integer, Image> cardFrontByID_MAP = new HashMap<>();
    private Map<Integer, String> cardNameByID_MAP = new HashMap<>();

    public GameSetup() {
        cardsFront = new Image[52 + maxJokers];
        cardsBack = null;
        initializeCards();
    }

    private void initializeCards() {
        String[] cardNames = new String[] {
                "Ace of Hearts", "2 of Hearts", "3 of Hearts", "4 of Hearts", "5 of Hearts", "6 of Hearts", "7 of Hearts", "8 of Hearts", "9 of Hearts", "10 of Hearts", "Jack of Hearts", "Queen of Hearts", "King of Hearts",
                "Ace of Diamonds", "2 of Diamonds", "3 of Diamonds", "4 of Diamonds", "5 of Diamonds", "6 of Diamonds", "7 of Diamonds", "8 of Diamonds", "9 of Diamonds", "10 of Diamonds", "Jack of Diamonds", "Queen of Diamonds", "King of Diamonds",
                "Ace of Clubs", "2 of Clubs", "3 of Clubs", "4 of Clubs", "5 of Clubs", "6 of Clubs", "7 of Clubs", "8 of Clubs", "9 of Clubs", "10 of Clubs", "Jack of Clubs", "Queen of Clubs", "King of Clubs",
                "Ace of Spades", "2 of Spades", "3 of Spades", "4 of Spades", "5 of Spades", "6 of Spades", "7 of Spades", "8 of Spades", "9 of Spades", "10 of Spades", "Jack of Spades", "Queen of Spades", "King of Spades",
                "Red joker", "Black joker", "Red joker", "Black joker", "Red joker", "Black joker"
        };

        for (int i = 0; i < cardNames.length; i++) {
            cardNameByID_MAP.put(i, cardNames[i]);
            try {
                Image img = new Image(new File("dev/Cards/" + cardNames[i] + ".png").toURI().toString());
                cardFrontByID_MAP.put(i, img);
            } catch (Exception e) {
                System.out.println("Failed to find card: " + cardNames[i]);
                e.printStackTrace();
            }
        }
    }

    public String getCardNameByID(int ID) {
        return cardNameByID_MAP.getOrDefault(ID, "Invalid ID");
    }

    public Image getCardFrontByID(int ID) {
        return cardFrontByID_MAP.get(ID);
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

    public void resetCardFront(){
        String[] cardNames = new String[] {
                "Ace of Hearts", "2 of Hearts", "3 of Hearts", "4 of Hearts", "5 of Hearts", "6 of Hearts", "7 of Hearts", "8 of Hearts", "9 of Hearts", "10 of Hearts", "Jack of Hearts", "Queen of Hearts", "King of Hearts",
                "Ace of Diamonds", "2 of Diamonds", "3 of Diamonds", "4 of Diamonds", "5 of Diamonds", "6 of Diamonds", "7 of Diamonds", "8 of Diamonds", "9 of Diamonds", "10 of Diamonds", "Jack of Diamonds", "Queen of Diamonds", "King of Diamonds",
                "Ace of Clubs", "2 of Clubs", "3 of Clubs", "4 of Clubs", "5 of Clubs", "6 of Clubs", "7 of Clubs", "8 of Clubs", "9 of Clubs", "10 of Clubs", "Jack of Clubs", "Queen of Clubs", "King of Clubs",
                "Ace of Spades", "2 of Spades", "3 of Spades", "4 of Spades", "5 of Spades", "6 of Spades", "7 of Spades", "8 of Spades", "9 of Spades", "10 of Spades", "Jack of Spades", "Queen of Spades", "King of Spades",
                "Red joker", "Black joker", "Red joker", "Black joker", "Red joker", "Black joker"
        };
        for (int i = 0; i < cardNames.length; i++) {
            try {
                Image img = new Image(new File("dev/Cards/" + cardNames[i] + ".png").toURI().toString());
                cardFrontByID_MAP.replace(i, img);
            } catch (Exception e) {
                System.out.println("Failed to find card: " + cardNames[i]);
                e.printStackTrace();
            }
        }
    }

    public int getCurrentDecks() {
        return currentDecks;
    }

    public int getCurrentJokers() {
        return currentJokers;
    }
}
