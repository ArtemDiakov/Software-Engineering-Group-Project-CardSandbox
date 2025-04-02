package uk.ac.aber.dcs.gp16.System;

import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.List;

public class CurrentGame {
    private boolean debugPrints = false;
    private List<Deck> Decks; // List to store the decks in the current game
    //String backgroundimagePath = "src/main/resources/ASSETS/DefaultBackground.jpg";
    //Image backgroundImage = new Image(backgroundimagePath);


    public void CurrentGameRender(GameSetup gameSetup, AnchorPane root) {
        debugPrint(String.valueOf(root));
        debugPrint("Current Game Render Ran");

        Decks = new ArrayList<>();
        int jokersCreated = 0;


        int totalDecks = gameSetup.getCurrentDecks();
        // Grid-based positioning
        int gridCellWidth = 900 / 10;  // 90 pixels per column
        int gridCellHeight = 600 / 5;  // 120 pixels per row
        int startY = 2 * gridCellHeight; // Fixed row 2 for all decks

        for (int i = 0; i < totalDecks; i++) {
            int posX = (3 + i) * gridCellWidth; // Columns 3, 4, 5, 6
            int posY = startY;

            Deck deck = new Deck(posX, posY);
            Decks.add(deck);

            debugPrint("\nNew deck : ");
            for (int cardIteration = 0; cardIteration < 52 + gameSetup.getCurrentJokers(); cardIteration++) {
                if (cardIteration <= 51) {
                    deck.addCard(gameSetup, cardIteration);
                } else {
                    deck.addCard(gameSetup, 52 + jokersCreated % 2);
                    if (52 + jokersCreated % 2 == 52) {
                        debugPrint("Red joker : ");
                    } else {
                        debugPrint("Black joker : ");
                    }
                    jokersCreated++;
                }
            }

            deck.drawTopCard(gameSetup, root);
        }
    }

    // Debug print method
    public void debugPrint(String msg) {
        if (debugPrints) {
            System.out.println(msg);
        }
    }



}



