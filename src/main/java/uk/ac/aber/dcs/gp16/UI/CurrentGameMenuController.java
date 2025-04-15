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
    private ImageView SelectMenu;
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

    private double mouseX;
    private double mouseY;

    @FXML
    public void initialize() {
        MoveMenu.setVisible(false);
        CardFaceMenu.setVisible(false);
        background.setImage(BaseController.gameSetup.getBackground());
        currentGame.CurrentGameRender(BaseController.gameSetup, root);

        root.setOnMouseClicked(event -> {
            mouseX = event.getSceneX();
            mouseY = event.getSceneY();
            double offsetY = -20;

            if (event.getButton() == MouseButton.SECONDARY && !cooldown) { // Right-click
                cooldown = true;
                CardFaceMenu.setLayoutX(mouseX);
                CardFaceMenu.setLayoutY(mouseY + offsetY);
                CardFaceMenu.setVisible(true);
                MoveMenu.setVisible(false);
            } else if (event.getButton() == MouseButton.PRIMARY && !cooldown) { // Left-click
                cooldown = true;
                SelectMenu.setLayoutX(mouseX);
                SelectMenu.setLayoutY(mouseY + offsetY);
                SelectMenu.setVisible(true);
                MoveMenu.setVisible(false);
            }
        });

        root.setOnMouseMoved(event -> {
            double mouseX = event.getSceneX();
            double mouseY = event.getSceneY();
            double threshold = 150;

            double distToCardMenu = Math.hypot(mouseX - CardFaceMenu.getLayoutX(), mouseY - CardFaceMenu.getLayoutY());
            double distToMoveMenu = Math.hypot(mouseX - MoveMenu.getLayoutX(), mouseY - MoveMenu.getLayoutY());
            double distToSelectMenu = Math.hypot(mouseX - SelectMenu.getLayoutX(), mouseY - SelectMenu.getLayoutY());

            if (distToCardMenu > threshold) {
                CardFaceMenu.setVisible(false);
                cooldown = false;
            }

            if (distToMoveMenu > threshold) {
                MoveMenu.setVisible(false);
                cooldown = false;
            }

            if (distToSelectMenu > threshold) {
                SelectMenu.setVisible(false);
                cooldown = false;
            }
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

            CardFaceMenu.setVisible(false);
            cooldown = true;
            PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
            delay.setOnFinished(e -> cooldown = false);
            delay.play();
        });

        SelectMenu.setOnMouseClicked(event -> {
            double clickY = event.getY();
            BaseController.sounds.playButtonSound();

            if (clickY <= 75) {
                SelectSingle();
            } else {
                Rotate();
            }

            SelectMenu.setVisible(false);
            cooldown = true;
            PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
            delay.setOnFinished(e -> cooldown = false);
            delay.play();
        });
    }

    private void SelectSingle() {
        MoveMenu.setLayoutX(mouseX);
        MoveMenu.setLayoutY(mouseY);
        MoveMenu.setVisible(true);
        SelectMenu.setVisible(false);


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

            MoveMenu.setVisible(false);
            cooldown = true;
            PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
            delay.setOnFinished(e -> cooldown = false);
            delay.play();
        });
    }


    private void Shuffle() {
        System.out.println("Random method called");
        //deck.shuffle()
    }

    private void Bottom() {
        //Card topCard = deck.getTopCard();
        //deck.removeTopCard();

        //deck.addCardAtIndex(topCard, 0);
    }

    private void Random() {
        System.out.println("Random method called");
        //Card topCard = deck.getTopCard();
        //deck.removeTopCard();
        //int totalCards = deck.size() + gameSetup.getCurrentJokers()
        //int randIndex = (int)(Math.random() * (totalCards + 1));

        //deck.addCardAtIndex(topCard, randIndex);
    }

    private void Deal() {
        System.out.println("Deal method called");
    }

    private void Move(){System.out.println("Move method called");}

    private void Rotate(){System.out.println("Rotate method called");}

    private void Flip(){System.out.println("Flip method called");}

    private void Reveal(){System.out.println("Reveal method called");}

    @FXML
    private void SettingsButtonPressed(){
        sounds.playButtonSound();
        sceneManager.changeScene("SettingsMenu.fxml");
    }


}
