package uk.ac.aber.dcs.gp16.System;
import javafx.scene.image.Image;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GameSetup {
    private boolean debugPrints = false;
    private boolean gameStarted = false; //bool for controlling game state

    private int minJokers = 0;
    private int maxJokers = 6;
    private int currentJokers = 0;

    private int minDecks = 1;
    private int maxDecks = 4;
    private int currentDecks = 1;

    // Base deck without jokers
//    private static final List<String> BASE_DECK = Arrays.asList(
//            "Ace of Hearts", "2 of Hearts", "3 of Hearts", "4 of Hearts", "5 of Hearts", "6 of Hearts", "7 of Hearts",
//            "8 of Hearts", "9 of Hearts", "10 of Hearts", "Jack of Hearts", "Queen of Hearts", "King of Hearts",
//            "Ace of Diamonds", "2 of Diamonds", "3 of Diamonds", "4 of Diamonds", "5 of Diamonds", "6 of Diamonds",
//            "7 of Diamonds", "8 of Diamonds", "9 of Diamonds", "10 of Diamonds", "Jack of Diamonds", "Queen of Diamonds",
//            "King of Diamonds", "Ace of Clubs", "2 of Clubs", "3 of Clubs", "4 of Clubs", "5 of Clubs", "6 of Clubs",
//            "7 of Clubs", "8 of Clubs", "9 of Clubs", "10 of Clubs", "Jack of Clubs", "Queen of Clubs", "King of Clubs",
//            "Ace of Spades", "2 of Spades", "3 of Spades", "4 of Spades", "5 of Spades", "6 of Spades", "7 of Spades",
//            "8 of Spades", "9 of Spades", "10 of Spades", "Jack of Spades", "Queen of Spades", "King of Spades"
//    );

    // Joker types
//    private static final List<String> JOKER_TYPES = Arrays.asList("Red joker", "Black joker");

    private Image cardsBack;

    private Map<Integer, Image> cardFrontByID_MAP = new HashMap<>();
    private Map<Integer, String> cardNameByID_MAP = new HashMap<>();

    //starts the game if in correct state
    public void startGame() {
        if (gameStarted) {
            debugPrint("Game has already started.");
            return;
        }
        gameStarted = true;
        SetupFilledDecksOnCurrentGame();
        debugPrint("Game started with " + currentDecks + " decks and " + currentJokers + " jokers per deck.");
    }

    public GameSetup() {
        cardsBack = new Image("uk/ac/aber/dcs/gp16/UI/NewCards/DefaultStyle/Back of Card.png");
        //cardsBack = new Image("file:C:\\Users\\Ewan\\IdeaProjects\\group16\\dev\\NewCards\\DefaultStyle\\Back of uk.ac.aber.dcs.gp16.System.Card.png");

        File imageFile = new File("dev/NewCards/DefaultStyle/Back of Card.png");
        debugPrint("Image absolute path: " + imageFile.getAbsolutePath());

        if (!imageFile.exists()) {
            debugPrint("Image file not found at: " + imageFile.getAbsolutePath());
        } else {
            Image image = new Image("file:" + imageFile.getAbsolutePath());
            debugPrint("Image loaded successfully!");
        }

        initializeCards();
    }

    // Artem - Do you need to initialise exactly 52 cards + 6 jokers? Or what player has chosen? same goes for resetCardFront()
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

            // NOTE I USE ABS PATH FOR STUFF ATM SOMEONE FIX THIS LATER
            String imagePath = "file:C:\\Users\\Ewan\\IdeaProjects\\group16\\dev\\NewCards\\DefaultStyle\\" + cardNames[i] + ".png";
            //debugPrint("\nTrying to load card front from: " + imagePath);

            try {
                Image image = new Image(imagePath);    // Try to load the image


                if (image.isError()) {
                    debugPrint("Failed to load image: " + imagePath);
                } else {
                    if (debugPrints){debugPrint("Successfully loaded image for: " + cardNames[i]);}
                    cardFrontByID_MAP.put(i, image);
                }
            } catch (Exception e) {
                debugPrint("Error loading image for: " + cardNames[i]);
                e.printStackTrace();
            }
        }
    }



    public void setMultipleCardFront(Image[] cardFronts) {
        for (int i = 0; i < cardFronts.length; i++) {
            cardFrontByID_MAP.replace(i, cardFronts[i]);
        }
    }

    // NOTE FROM EWAN
    // Why redefine cardNames? It can be defined once to stop errors over time like changing one and not the other.
    //Artem - I agree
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
                debugPrint("Failed to find card: " + cardNames[i]);
                e.printStackTrace();
            }
        }
    }

    //Sets number of decks and checks for proper input
    public void setNumberOfDecks(int numDecks) {
        if (gameStarted) {
            debugPrint("Cannot change the number of decks after the game has started.");
            return;
        }
        if (numDecks < minDecks || numDecks > maxDecks) {
            debugPrint("Invalid number of decks. Must be between " + minDecks + " and " + maxDecks + ".");
            return;
        }
        currentDecks = numDecks;
        debugPrint("Number of decks set to: " + currentDecks);
    }

    //Sets number of jokers and checks for proper input
    public void setNumberOfJokers(int numJokers) {
        if (gameStarted) {
            debugPrint("Cannot change the number of jokers after the game has started.");
            return;
        }
        if (numJokers < minJokers || numJokers > maxJokers) {
            debugPrint("Invalid number of jokers. Must be between " + minJokers + " and " + maxJokers + ".");
            return;
        }
        currentJokers = numJokers;
        debugPrint("Number of jokers set to: " + currentJokers);
    }

    //ISSUE: current code for jokers is predictable and not equally distributed
    // Setups number of decks (including jokers) in a single hashmap cardNameByID_MAP
    private void SetupFilledDecksOnCurrentGame() {
        // clear hashmaps to avoid duplications
        cardNameByID_MAP.clear();
        cardFrontByID_MAP.clear();

        int idCounter = 0; // counter for assigning unique IDs

        // Setup decks
        for (int d = 0; d < currentDecks; d++) {
            for (String card : getStandardDeck()) { // Setup cards per deck
                cardNameByID_MAP.put(idCounter, card);
                cardFrontByID_MAP.put(idCounter, loadCardImage(card));
                idCounter++;
            }
            for (int j = 0; j < currentJokers; j++) { // Setup jokers per deck
                String jokerType = (j % 2 == 0) ? "Red Joker" : "Black Joker"; // Switch between black and red joker
                cardNameByID_MAP.put(idCounter, jokerType);
                cardFrontByID_MAP.put(idCounter, loadCardImage(jokerType));
                idCounter++;
            }
        }
        debugPrint("Deck initialized with " + currentDecks + " decks and " + currentJokers + " jokers per deck.");
    }

    //Gets standard deck of 52 with no jokers
    private List<String> getStandardDeck() {
        return Arrays.asList(
                "Ace of Hearts", "2 of Hearts", "3 of Hearts", "4 of Hearts", "5 of Hearts", "6 of Hearts", "7 of Hearts",
                "8 of Hearts", "9 of Hearts", "10 of Hearts", "Jack of Hearts", "Queen of Hearts", "King of Hearts",
                "Ace of Diamonds", "2 of Diamonds", "3 of Diamonds", "4 of Diamonds", "5 of Diamonds", "6 of Diamonds",
                "7 of Diamonds", "8 of Diamonds", "9 of Diamonds", "10 of Diamonds", "Jack of Diamonds", "Queen of Diamonds",
                "King of Diamonds", "Ace of Clubs", "2 of Clubs", "3 of Clubs", "4 of Clubs", "5 of Clubs", "6 of Clubs",
                "7 of Clubs", "8 of Clubs", "9 of Clubs", "10 of Clubs", "Jack of Clubs", "Queen of Clubs", "King of Clubs",
                "Ace of Spades", "2 of Spades", "3 of Spades", "4 of Spades", "5 of Spades", "6 of Spades", "7 of Spades",
                "8 of Spades", "9 of Spades", "10 of Spades", "Jack of Spades", "Queen of Spades", "King of Spades"
        );
    }
    // Artem - use this once BASE_DECK is uncommented
//    private List<String> getStandardDeck() {
//        return BASE_DECK;
//    }

    // Load card images
    private Image loadCardImage(String cardName) {
        try {
            return new Image("file:dev/NewCards/DefaultStyle/" + cardName + ".png");
        } catch (Exception e) {
            debugPrint("Error loading image for: " + cardName);
            return new Image("file:dev/NewCards/DefaultStyle/Placeholder.png"); // Use a default fallback image;
        }
    }


    public void resetcardBack(){cardsBack = new Image("uk/ac/aber/dcs/gp16/UI/NewCards/DefaultStyle/Back of Card.png");}

    public int getCurrentDecks() {
        return currentDecks;
    }

    public int getCurrentJokers() {
        return currentJokers;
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
        cardFrontByID_MAP.replace(ID, cardFront);
    }

    public Image getCardsBack() {
        return cardsBack;
    }

    // Debug print method
    private void debugPrint(String msg) {
        if (debugPrints) {
            System.out.println(msg);
        }
    }

    public boolean isGameStarted() {
        return gameStarted;
    }

}
