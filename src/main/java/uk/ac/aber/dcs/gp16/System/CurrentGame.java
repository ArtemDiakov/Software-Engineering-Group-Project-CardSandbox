package uk.ac.aber.dcs.gp16.System;

import javafx.scene.layout.AnchorPane;

import java.util.ArrayList;
import java.util.List;

public class CurrentGame {
    private List<Deck> Decks; // List to store the decks in the current game
    //String backgroundimagePath = "src/main/resources/ASSETS/DefaultBackground.jpg";
    //Image backgroundImage = new Image(backgroundimagePath);


    public void CurrentGameRender(GameSetup gameSetup, AnchorPane root) {
        System.out.println(root);
        System.out.println("Current Game Render Ran");

        Decks = new ArrayList<>();
        int jokersCreated = 0;


        int totalDecks = gameSetup.getCurrentDecks();
        int centerX = 400; // screen center X (adjust as needed)
        int centerY = 300; // fixed Y position
        int spacing = 150; // space between decks

        int startX = centerX - ((totalDecks - 1) * spacing / 2);    //  Just a calculation for offset

        for (int i = 0; i < totalDecks; i++) {
            int posX = startX + i * spacing;
            int posY = centerY;

            Deck deck = new Deck(posX, posY);
            Decks.add(deck);

            System.out.println("\nNew deck : ");
            for (int cardIteration = 0; cardIteration < 52 + gameSetup.getCurrentJokers(); cardIteration++) {
                if (cardIteration <= 51) {
                    deck.addCard(gameSetup, cardIteration);
                } else {
                    deck.addCard(gameSetup, 52 + jokersCreated % 2);
                    if (52 + jokersCreated % 2 == 52) {
                        System.out.println("Red joker : ");
                    } else {
                        System.out.println("Black joker : ");
                    }
                    jokersCreated++;
                }
            }

            deck.drawTopCard(gameSetup, root);
        }
    }



}



