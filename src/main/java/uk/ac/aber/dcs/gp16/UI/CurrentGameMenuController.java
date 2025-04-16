package uk.ac.aber.dcs.gp16.UI;

import javafx.animation.PauseTransition;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import uk.ac.aber.dcs.gp16.System.Card;
import uk.ac.aber.dcs.gp16.System.CurrentGame;
import uk.ac.aber.dcs.gp16.System.Deck;

public class CurrentGameMenuController extends BaseController {

    @FXML
    private ImageView selectMenu;
    @FXML
    private ImageView background;
    @FXML
    private ImageView CardFaceMenu;
    @FXML
    private ImageView MoveMenu;

    @FXML
    private AnchorPane root;
    private boolean cooldown = false;
    private CurrentGame currentGame = new CurrentGame();
    DeckGroupController deckCtrl;

    @FXML
    public void initialize() {
        MoveMenu.setVisible(false);
        CardFaceMenu.setVisible(false);
        background.setImage(BaseController.gameSetup.getBackground());
        currentGame.CurrentGameRender(BaseController.gameSetup, root);

        root.setOnMouseClicked(event -> {
            double mouseX = event.getSceneX();
            double mouseY = event.getSceneY();
            double offsetY = -150;
            double offsetX = -50;

            if (event.getButton() == MouseButton.SECONDARY && !MoveMenu.isVisible() && BaseController.closestDeckController != null) {
                // Find the node under the mouse
                javafx.scene.Node clickedNode = event.getPickResult().getIntersectedNode();

                // Check if it's a deck image
                if (clickedNode instanceof ImageView && clickedNode.getId() != null && clickedNode.getId().equals("deckRoot")) {
                    if (clickedNode.getUserData() instanceof DeckGroupController deckCtrl) {
                        deckCtrl.registerAsClosestDeck();
                    }
                }

                cooldown = true;

                // Hide the other menu if it's visible
                if (MoveMenu.isVisible()) {
                    MoveMenu.setVisible(false);
                }

                // Show the CardFaceMenu
                CardFaceMenu.setLayoutX(BaseController.closestDeckController.Xpos + offsetX);
                CardFaceMenu.setLayoutY(BaseController.closestDeckController.Ypos + offsetY);
                CardFaceMenu.setVisible(true);
            }
            if (event.getButton() == MouseButton.PRIMARY && !CardFaceMenu.isVisible() && BaseController.closestDeckController != null) {
                // Find the node under the mouse
                javafx.scene.Node clickedNode = event.getPickResult().getIntersectedNode();

                // Check if it's a deck image
                if (clickedNode instanceof ImageView && clickedNode.getId() != null && clickedNode.getId().equals("deckRoot")) {
                    if (clickedNode.getUserData() instanceof DeckGroupController deckCtrl) {
                        deckCtrl.registerAsClosestDeck();
                    }
                }

                cooldown = true;

                // Hide the other menu if it's visible
                if (CardFaceMenu.isVisible()) {
                    CardFaceMenu.setVisible(false);
                }

                // Show the CardFaceMenu
                MoveMenu.setLayoutX(BaseController.closestDeckController.Xpos);
                MoveMenu.setLayoutY(BaseController.closestDeckController.Ypos + offsetY);
                MoveMenu.setVisible(true);
            }
        });


        root.setOnMouseMoved(event -> {
            double mouseX = event.getSceneX();
            double mouseY = event.getSceneY();
            double threshold = 300;

            double distToCardMenu = Math.hypot(mouseX - CardFaceMenu.getLayoutX(), mouseY - CardFaceMenu.getLayoutY());
            double distToMoveMenu = Math.hypot(mouseX - MoveMenu.getLayoutX(), mouseY - MoveMenu.getLayoutY());

            if (distToCardMenu > threshold) {
                CardFaceMenu.setVisible(false);
                cooldown = false;
            }

            if (distToMoveMenu > threshold) {
                MoveMenu.setVisible(false);
                cooldown = false;
            }
        });

        MoveMenu.setOnMouseClicked(event -> {
            double clickY = event.getY();
            BaseController.sounds.playButtonSound();

            if (clickY <= 50) {
                Move();
            } else if (clickY <= 64) {
                Flip();
            } else if (clickY <= 100) {
                Reveal();
            } else {
                Rotate();
            }

            // Hide MoveMenu after a click
            MoveMenu.setVisible(false);

            cooldown = true;
            PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
            delay.setOnFinished(e -> cooldown = false);
            delay.play();
        });

        CardFaceMenu.setOnMouseClicked(event -> {
            double clickY = event.getY();
            BaseController.sounds.playButtonSound();

            if (clickY <= 50) {
                Shuffle();
            } else if (clickY <= 64) {
                Bottom();
            } else if (clickY <= 100) {
                Random();
            } else {
                Deal();
            }
        });

    }

    private void Shuffle() {
        if (BaseController.closestDeckController != null) {
            DeckGroupController deckCtrl = BaseController.closestDeckController;
            deckCtrl.ShuffleDeck(); // Shuffle the actual deck
            CardFaceMenu.setVisible(false);
        } else {
            System.out.println("No deck selected for shuffling!");
        }
    }



    private void Bottom() {
        System.out.println("Bottom method called");
        CardFaceMenu.setVisible(false);

        deckCtrl = BaseController.closestDeckController;
        Deck deck = deckCtrl.getDeck();
        Card topCard = deck.getTopCard();
        Card bottomCard = deck.getBottomCard();

        System.out.println("Top card: " + topCard.ShowName());
        deck.removeTopCard();

        System.out.println("Bottom card: " + bottomCard.ShowName());
        deck.addCardAtIndex(topCard, 0);
        bottomCard = deck.getBottomCard();
        System.out.println("Bottom card after swap: " + bottomCard.ShowName());

    }

    private void Random() {
        System.out.println("Random method called");
        CardFaceMenu.setVisible(false);

        deckCtrl = BaseController.closestDeckController;
        Deck deck = deckCtrl.getDeck();
        Card topCard = deck.getTopCard();
        deck.removeTopCard();
        int totalCards = deck.getCards().size() + gameSetup.getCurrentJokers() + 1;
        System.out.println("Total cards in deck: " + totalCards);
        int randIndex = (int)(Math.random() * (totalCards-1));
        System.out.println("Random index: " + randIndex);
        System.out.println("Top card: " + topCard.ShowName());
        System.out.println("Card at index " + randIndex + ": " + deck.getCards().get(randIndex).ShowName());

        deck.addCardAtIndex(topCard, randIndex);
        topCard = deck.getTopCard();
        deckCtrl.playShuffleAnimation();
        BaseController.sounds.playShuffleSound();
        System.out.println("Top card after swap: " + topCard.ShowName());
        System.out.println("Card after swap at index " + randIndex + ": " + deck.getCards().get(randIndex).ShowName());

    }

    private void Deal() {
        System.out.println("Deal method called");
        CardFaceMenu.setVisible(false);
    }

    private void Move(){
        System.out.println("Move method called");
        MoveMenu.setVisible(false);
    }

    private void Rotate(){
        System.out.println("Rotate method called");
        MoveMenu.setVisible(false);}

    private void Flip(){
        System.out.println("Flip method called");
        MoveMenu.setVisible(false);
    }

    private void Reveal(){
        System.out.println("Reveal method called");
        MoveMenu.setVisible(false);
    }

    @FXML
    private void SettingsButtonPressed(){
        sounds.playButtonSound();
        sceneManager.changeScene("SettingsMenu.fxml");
    }


}
