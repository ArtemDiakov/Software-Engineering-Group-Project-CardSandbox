package uk.ac.aber.dcs.gp16.System;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import uk.ac.aber.dcs.gp16.UI.BaseController;

import java.io.File;
import java.util.*;
import java.security.SecureRandom;

public class GameSetup {
    private boolean debugPrints = false;
    private boolean gameStarted = false; //bool for controlling game state
    private int currentJokers = 0;
    private int currentDecks = 1;
    public int preset = 0;
    private SecureRandom random = new SecureRandom();

    // Base deck without jokers
    private static final List<String> BASE_DECK = Arrays.asList(
            "Ace of Hearts", "2 of Hearts", "3 of Hearts", "4 of Hearts", "5 of Hearts", "6 of Hearts", "7 of Hearts", "8 of Hearts", "9 of Hearts", "10 of Hearts", "Jack of Hearts", "Queen of Hearts", "King of Hearts",
            "Ace of Diamonds", "2 of Diamonds", "3 of Diamonds", "4 of Diamonds", "5 of Diamonds", "6 of Diamonds", "7 of Diamonds", "8 of Diamonds", "9 of Diamonds", "10 of Diamonds", "Jack of Diamonds", "Queen of Diamonds",
            "King of Diamonds", "Ace of Clubs", "2 of Clubs", "3 of Clubs", "4 of Clubs", "5 of Clubs", "6 of Clubs", "7 of Clubs", "8 of Clubs", "9 of Clubs", "10 of Clubs", "Jack of Clubs", "Queen of Clubs", "King of Clubs",
            "Ace of Spades", "2 of Spades", "3 of Spades", "4 of Spades", "5 of Spades", "6 of Spades", "7 of Spades", "8 of Spades", "9 of Spades", "10 of Spades", "Jack of Spades", "Queen of Spades", "King of Spades",
            "Red joker", "Black joker"
    );

    private Image cardsBack = new Image(getClass().getResource("/ASSETS/NewCards/DefaultStyle/BackOfCard.png").toExternalForm());
    private Image background = new Image(getClass().getResource("/ASSETS/DefaultBackground.jpg").toExternalForm());

    private Map<Integer, Image> cardFrontByID_MAP;
    private Map<Integer, String> cardNameByID_MAP;

    //starts the game if in correct state
    public void startGame() {
        if (gameStarted) {  // This is wrong it will only allow 1 game
            debugPrint("Game has already started.");
            debugPrint("The game needs to clear the old game or something.");
            return;
        }
        gameStarted = true;
        debugPrint("Game started with " + currentDecks + " decks and " + currentJokers + " jokers per deck.");
    }

    public GameSetup() {
        cardNameByID_MAP = new HashMap<>();
        cardFrontByID_MAP = new HashMap<>();
        SetupFilledDecksOnCurrentGame();
        int randomSetup = random.nextInt(5);
        if (randomSetup == 0) {
            preset = 0;
            setMultipleCardFront(new File("src/main/resources/ASSETS/GoldFantasyFront"));
            setCardsBack(new Image(
                    getClass().getClassLoader().getResource("ASSETS/Gold Fantasy Preset.Back/back_black_design_02.png").toExternalForm()
            ));
            setBackground(new Image(getClass().getResource("/ASSETS/PokerTable.png").toExternalForm()));
        }
        if (randomSetup == 1) {
            preset = 1;
            setMultipleCardFront(new File("src/main/resources/ASSETS/Pixel Fantasy Front"));
            setCardsBack(new Image(
                    getClass().getClassLoader().getResource("ASSETS/Pixel Fantasy Back/card-back1.png").toExternalForm()
            ));
            setBackground(new Image(getClass().getResource("/ASSETS/SandBackground.png").toExternalForm()));
        }
        if (randomSetup == 2) {
            preset = 2;
            setMultipleCardFront(new File("src/main/resources/ASSETS/Playing Cards Pixelart Front"));
            setCardsBack(new Image(getClass().getClassLoader().getResource("ASSETS/Playing Cards Pixelart Back/Card Back 3.png").toExternalForm()));
            setBackground(new Image(getClass().getResource("/ASSETS/WoodBackground.png").toExternalForm()));
        }
        if (randomSetup == 3) {
            preset = 3;
            setMultipleCardFront(new File("src/main/resources/ASSETS/Hand Drawn Cards Front"));
            setCardsBack(new Image(getClass().getClassLoader().getResource("ASSETS/Hard Drawn Cards Back/Back Blue.png").toExternalForm()));
            setBackground(new Image(getClass().getResource("/ASSETS/PoolTable.png").toExternalForm()));
        }
        else{
            preset = 4;
        }
        System.out.println(randomSetup);
    }

    public void setMultipleCardFront(File folder) {
        if (folder == null || !folder.exists() || !folder.isDirectory()) {
            System.out.println("Invalid folder path: " + folder);
            return;
        }

        File[] imageFiles = folder.listFiles((dir, name) ->
                name.toLowerCase().matches("\\d+\\.(png|jpg|jpeg|gif|bmp)")
        );

        if (imageFiles == null || imageFiles.length == 0) {
            System.out.println("No image files found in the folder: " + folder);
            return;
        }

        Arrays.sort(imageFiles, Comparator.comparingInt(f -> {
            try {
                return Integer.parseInt(f.getName().replaceAll("\\D+", ""));
            } catch (NumberFormatException e) {
                System.err.println("Skipping file due to invalid format: " + f.getName());
                return Integer.MAX_VALUE;
            }
        }));

        for (int i = 0; i < imageFiles.length; i++) {
            File imageFile = imageFiles[i];
            int finalI = i;
            Platform.runLater(() -> {
                Image cardImage = new Image(imageFile.toURI().toString());
                setCardFrontByID(finalI, cardImage);
            });
        }
    }


    //Sets number of decks and checks for proper input
    public void setNumberOfDecks(int numDecks) {
        if (gameStarted) {
            debugPrint("Cannot change the number of decks after the game has started.");
            return;
        }

        int minDecks = 1;
        int maxDecks = 4;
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

        int minJokers = 0;
        int maxJokers = 6;
        if (numJokers < minJokers || numJokers > maxJokers) {
            debugPrint("Invalid number of jokers. Must be between " + minJokers + " and " + maxJokers + ".");
            return;
        }
        currentJokers = numJokers;
        debugPrint("Number of jokers set to: " + currentJokers);
    }

    public void SetupFilledDecksOnCurrentGame() {
        // Ensure maps are initialized
        if (cardNameByID_MAP == null) {
            System.out.println("cardNameByID_MAP is NULL before clearing! Initializing...");
            cardNameByID_MAP = new HashMap<>();
        }
        if (cardFrontByID_MAP == null) {
            System.out.println("cardFrontByID_MAP is NULL before clearing! Initializing...");
            cardFrontByID_MAP = new HashMap<>();
        }

        // Clear existing data
        cardNameByID_MAP.clear();
        cardFrontByID_MAP.clear();

        int idCounter = 0; // counter for assigning unique IDs

        // Setup cards per deck
        for (String card : BASE_DECK) {
            cardNameByID_MAP.put(idCounter, card);
            String imagePath = "/ASSETS/NewCards/DefaultStyle/" + card + ".png";// Handle spaces in filenames
            Image image = new Image(getClass().getResource(imagePath).toExternalForm());

            if (image.isError()) {
                System.out.println("Error loading card image: " + imagePath);
            }

            cardFrontByID_MAP.put(idCounter, image);
            idCounter++;
        }

        // Add Jokers (fixing how many are added)
        for (int i = 0; i < currentJokers; i++) {
            boolean joker = false;
            if(!joker) {
                cardNameByID_MAP.put(idCounter, "Red joker");
                String imagePath = "/ASSETS/NewCards/DefaultStyle/Red Joker.png";  // Corrected joker path
                Image image = new Image(getClass().getResource(imagePath).toExternalForm());

                if (image.isError()) {
                    System.out.println("Error loading joker image: " + imagePath);
                }

                cardFrontByID_MAP.put(idCounter, image);
                idCounter++;
                joker = true;
            }
            if(joker) {
                cardNameByID_MAP.put(idCounter, "Black joker");
                String imagePath = "/ASSETS/NewCards/DefaultStyle/Black Joker.png";  // Corrected joker path
                Image image = new Image(getClass().getResource(imagePath).toExternalForm());

                if (image.isError()) {
                    System.out.println("Error loading joker image: " + imagePath);
                }

                cardFrontByID_MAP.put(idCounter, image);
                idCounter++;
                joker = false;
            }
        }
        debugPrint("Total cards in the deck after setup: " + cardNameByID_MAP.size());
        debugPrint("Deck initialized with " + currentDecks + " decks and " + currentJokers + " jokers per deck.");
    }

    public void resetcardBack(){cardsBack = new Image(getClass().getResource("/ASSETS/NewCards/DefaultStyle/BackOfCard.png").toExternalForm());}
    public int getCurrentDecks() {
        return currentDecks;
    }
    public int getCurrentJokers() {
        return currentJokers;
    }
    public String getCardNameByID(int ID) {
        if (ID >= 0 && ID < cardNameByID_MAP.size()) {
            return cardNameByID_MAP.getOrDefault(ID, "Invalid ID");
        } else {
            return "Invalid ID";
        }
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
    public boolean isGameStarted() {
        return gameStarted;
    }
    public void resetCardFronts(){
        SetupFilledDecksOnCurrentGame();
    }
    public void setBackground(Image newBackground){
        background = newBackground;
    }
    public Image getBackground(){
        return background;
    }
    public void resetBackground(){
        background = new Image(getClass().getResource("/ASSETS/DefaultBackground.jpg").toExternalForm());
    }
    public void setGameStarted(boolean gameStarted) {
        this.gameStarted = gameStarted;
    }

    // Debug print method
    public void debugPrint(String msg) {
        if (debugPrints) {
            System.out.println(msg);
        }
    }
}
