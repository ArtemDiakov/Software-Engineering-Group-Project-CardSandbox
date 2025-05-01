package uk.ac.aber.dcs.gp16.UI;

import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;
import uk.ac.aber.dcs.gp16.System.Card;
import uk.ac.aber.dcs.gp16.System.Deck;
import javafx.geometry.Point2D;

import javafx.scene.control.Label;
import java.util.HashMap;
import java.util.Map;

public class DeckGroupController {
    @FXML
    private ImageView deckRoot;
    private Deck deck;
    public double Ypos;
    public double Xpos;
    @FXML
    private Label amountOfCards;

    public void setDeck(Deck deck) {
        this.deck = deck;
    }

    public Deck getDeck() {
        return deck;
    }

    @FXML
    public void initialize() {
        deckRoot.setId("deckRoot");
        deckRoot.setUserData(this); // optional, if you're using it elsewhere
        deckRoot.setImage(BaseController.gameSetup.getCardsBack());
        if (BaseController.gameSetup.preset == 2) {
            deckRoot.setFitHeight(120);
            deckRoot.setFitWidth(120);
        }
        if (BaseController.gameSetup.preset == 1) {
            deckRoot.setFitHeight(90);
            deckRoot.setFitWidth(90);
        }
        if (BaseController.gameSetup.preset == 3) {
            deckRoot.setFitHeight(90);
            deckRoot.setFitWidth(90);
        }
        if (BaseController.gameSetup.preset == 0) {
            deckRoot.setFitHeight(100);
            deckRoot.setFitWidth(100);
        }

        // Set this DeckGroupController as the "selected deck"
        deckRoot.setOnMouseClicked(mouseEvent -> {
            double mouseX = mouseEvent.getSceneX();
            double mouseY = mouseEvent.getSceneY();
            double threshold = 100;

            Point2D deckPos = deckRoot.localToScene(0, 0);
            double distToDeck = Math.hypot(mouseX - deckPos.getX(), mouseY - deckPos.getY());
            Xpos = deckPos.getX();
            Ypos = deckPos.getY();

            if (distToDeck < threshold) {
                BaseController.closestDeckController = this;
                System.out.println("Deck selected: " + deck.getTopCard().ShowName());
            } else if (distToDeck > threshold && BaseController.closestDeckController != null) {
                BaseController.closestDeckController = null;
            }
        });
    }

    public void ShuffleDeck() {
        System.out.println("ShuffleDeck method called from DeckGroupController");
        if (BaseController.closestDeckController == this) {
            deck.shuffle();
            playShuffleAnimation();
            BaseController.sounds.playShuffleSound();
            BaseController.closestDeckController = null;
        } else {
            System.out.println("Deck not selected for shuffling!");
        }
    }


    private boolean isShuffling = false;


    public void playShuffleAnimation() {
        BaseController.sounds.playShuffleSound();
        if (isShuffling) return;
        isShuffling = true;

        TranslateTransition moveLeft = new TranslateTransition(Duration.millis(100), deckRoot);
        moveLeft.setByX(-10);

        TranslateTransition moveRight = new TranslateTransition(Duration.millis(100), deckRoot);
        moveRight.setByX(20);

        TranslateTransition moveBack = new TranslateTransition(Duration.millis(100), deckRoot);
        moveBack.setByX(-10);

        SequentialTransition shuffle = new SequentialTransition(moveLeft, moveRight, moveBack);
        shuffle.setCycleCount(2);
        shuffle.setOnFinished(e -> isShuffling = false);
        shuffle.play();
    }

    /*
    public void registerAsClosestDeck() {
        BaseController.closestDeckController = this;
    }
     */

    // NOTE NEED TO UPDATE CARD COUNT
    public void UpdateDeckVisually() {
        if (deck.getCards().isEmpty()) {
            // clear the image
            deckRoot.setImage(null);
            // hide the label
            amountOfCards.setVisible(false);
            System.out.println("Deck is empty; image cleared and label hidden.");
        } else {
            // Show the top card's image
            deckRoot.setImage(deck.getTopCard().returnFacingImageOfCard());
        }
    }

    public void revealDeck() {
        System.out.println("Reveal method called");

        // Store original flip states
        Map<Card, Boolean> originalStates = new HashMap<>();
        for (Card card : deck.getCards()) {
            originalStates.put(card, card.getFlip());
            if (!card.getFlip()) {
                card.faceCardUp();
            }
        }

        UpdateDeckVisually(); // Update display to show all cards face-up

        // Pause for 5 seconds before restoring original states
        PauseTransition pause = new PauseTransition(Duration.seconds(5));
        pause.setOnFinished(event -> {
            for (Card card : deck.getCards()) {
                if (!originalStates.get(card)) {
                    card.faceCardDown(); // Restore only if it was originally face-down
                }
            }
            UpdateDeckVisually(); // Update the display again
        });

        pause.play(); // Start the timer
    }

    public Node getDeckRoot() {
        return deckRoot; // Now correct: ImageView IS a Node
    }
}
