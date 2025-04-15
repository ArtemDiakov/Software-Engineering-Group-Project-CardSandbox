package uk.ac.aber.dcs.gp16.UI;

import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.util.Duration;
import uk.ac.aber.dcs.gp16.System.Deck;

public class DeckGroupController {
    private Deck deck;

    public void setDeck(Deck deck) {
        this.deck = deck;
    }


    // This is a click on the deck this should decide which menu to show after this its dependent on which menus are visible
    public void clickDeck(MouseEvent mouseEvent) {
        System.out.println("click deck");
        System.out.println(mouseEvent);
    }


    public void clickedSelectMenu(MouseEvent mouseEvent) {
        System.out.println("click select menu");
        System.out.println(mouseEvent);
        //System.out.println(deck.getTopCard().ShowName());
        //deck.shuffle();
        //playShuffleAnimation();
    }


    private boolean isShuffling = false;

    @FXML
    private ImageView deckRoot;

    @FXML
    public void initialize() {
        deckRoot.setImage(BaseController.gameSetup.getCardsBack());
    }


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




}
