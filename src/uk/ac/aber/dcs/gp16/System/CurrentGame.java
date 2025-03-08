package uk.ac.aber.dcs.gp16.System;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.util.ArrayList;
import java.util.List;

public class CurrentGame {
    private List<Deck> Decks; // List to store the decks in the current game
    String backgroundimagePath = "uk/ac/aber/dcs/gp16/UI/DefaultBackground.jpg";
    Image backgroundImage = new Image(backgroundimagePath);

    public CurrentGame(GameSetup gameSetup, StackPane root) {
        Decks = new ArrayList<>();


        // Setup table background
        String imagePath = "file:dev/UI%20assets/BackGround/DefaultBackground.jpg";
        Image image = new Image(imagePath);

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(800);        // TODO Pass a param which is set inside main or something instead of using the fixed numbers
        imageView.setFitHeight(600);        // TODO Pass a param which is set inside main or something instead of using the fixed numbers
        root.getChildren().add(0, imageView);


        // Create the amount of decks that have been passed from gameSetup.
        for (int iterationOfCurrentDecks = 0; iterationOfCurrentDecks < gameSetup.getCurrentDecks(); iterationOfCurrentDecks++) {
            //TODO Need to calculate where to place the decks depending on how many decks exist this will be done with an array most likely
            // IE positionsForCards = {[0,0]}, {[-5,0], [5,0]}, {[-10,0], [0,0], [-10,0]} and so on

            Deck deck = new Deck(400,300, root);  // Create a new deck  NOTE THIS SHOULD BE THE positionsForCards that i spoke about
            Decks.add(deck);  // Add the deck to the list of decks inside the current game

            // Adds all cards to a deck
            for (int cardIteration = 0; cardIteration < 52 + gameSetup.getCurrentJokers(); cardIteration++) {   // 52 + jokers
                deck.addCard(gameSetup, cardIteration);
            }

            deck.drawTopCard(gameSetup, root);  // After creating a deck and adding all element we draw it
        }

        //System.out.println("Cards in the first deck:");
        //Decks.get(0).printDeck();  // Print all cards in the first deck
    }
    public Image getBackground(){
        return backgroundImage;
    }
    public void setBackground(Image backgroundImage){
        this.backgroundImage = backgroundImage;
    }
}
