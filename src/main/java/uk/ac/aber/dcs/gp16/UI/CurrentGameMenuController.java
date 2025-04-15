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

    @FXML
    public void initialize() {
        MoveMenu.setVisible(false);
        CardFaceMenu.setVisible(false);
        background.setImage(BaseController.gameSetup.getBackground());
        currentGame.CurrentGameRender(BaseController.gameSetup, root);
        root.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                // Check if the right mouse button was clicked
                if (event.getButton() == MouseButton.SECONDARY) { // Right-click
                    // Get the mouse position on the pane
                    double mouseX = event.getSceneX();
                    double mouseY = event.getSceneY();

                    // Apply an offset to the Y-coordinate
                    double offsetY = -20; // You can change this offset as needed

                    // Move the ImageView to the mouse position with the Y offset
                    CardFaceMenu.setLayoutX(mouseX);
                    CardFaceMenu.setLayoutY(mouseY + offsetY); // Add the offset to Y
                    CardFaceMenu.setVisible(true);
                }
            }
        });
        root.setOnMouseMoved(event -> {
            double mouseX = event.getSceneX();
            double mouseY = event.getSceneY();

            // Get the current position of the ImageView
            double imageViewX = CardFaceMenu.getLayoutX();
            double imageViewY = CardFaceMenu.getLayoutY();

            // Calculate the distance between the mouse and the ImageView
            double distance = Math.sqrt(Math.pow(mouseX - imageViewX, 2) + Math.pow(mouseY - imageViewY, 2));

            // Define a threshold distance (e.g., 100 pixels)
            double threshold = 150;

            // If the distance exceeds the threshold, hide the ImageView
            if (distance > threshold) {
                CardFaceMenu.setVisible(false);
            }
        });
        CardFaceMenu.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                // Get the Y-coordinate of the mouse click relative to the ImageView
                double clickY = event.getY();

                // ImageView height is 256 pixels, split into 4 segments of 64 pixels each
                if (clickY <= 50) {
                    BaseController.sounds.playButtonSound();
                    Shuffle(); // Top segment
                } else if (clickY <= 64) {
                    BaseController.sounds.playButtonSound();
                    Bottom(); // Second segment
                } else if (clickY <= 100) {
                    BaseController.sounds.playButtonSound();
                    Random(); // Third segment
                } else {
                    BaseController.sounds.playButtonSound();
                    Deal(); // Bottom segment
                }
            }
        });
        root.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                // Check if the left mouse button was clicked
                if (event.getButton() == MouseButton.PRIMARY && !cooldown) { // Right-click
                    // Get the mouse position on the pane
                    double mouseX = event.getSceneX();
                    double mouseY = event.getSceneY();

                    // Apply an offset to the Y-coordinate
                    double offsetY = -20; // You can change this offset as needed

                    // Move the ImageView to the mouse position with the Y offset
                    MoveMenu.setLayoutX(mouseX);
                    MoveMenu.setLayoutY(mouseY + offsetY); // Add the offset to Y
                    MoveMenu.setVisible(true);
                }
            }
        });
        root.setOnMouseMoved(event -> {
            double mouseX = event.getSceneX();
            double mouseY = event.getSceneY();

            // Get the current position of the ImageView
            double imageViewX = MoveMenu.getLayoutX();
            double imageViewY = MoveMenu.getLayoutY();

            // Calculate the distance between the mouse and the ImageView
            double distance = Math.sqrt(Math.pow(mouseX - imageViewX, 2) + Math.pow(mouseY - imageViewY, 2));

            // Define a threshold distance (e.g., 100 pixels)
            double threshold = 150;

            // If the distance exceeds the threshold, hide the ImageView
            if (distance > threshold) {
                MoveMenu.setVisible(false);
            }
        });
        MoveMenu.setOnMouseClicked(new EventHandler<MouseEvent>() {
            @Override
            public void handle(MouseEvent event) {
                // Get the Y-coordinate of the mouse click relative to the ImageView
                double clickY = event.getY();

                // ImageView height is 256 pixels, split into 4 segments of 64 pixels each
                if (clickY <= 50) {
                    BaseController.sounds.playButtonSound();
                    Move();// Top segment
                    MoveMenu.setVisible(false);
                    cooldown = true;
                    PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
                    delay.setOnFinished(e -> cooldown = false);
                    delay.play();
                } else if (clickY <= 64) {
                    BaseController.sounds.playButtonSound();
                    Flip(); // Second segment
                    MoveMenu.setVisible(false);
                    cooldown = true;
                    PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
                    delay.setOnFinished(e -> cooldown = false);
                    delay.play();
                } else if (clickY <= 100) {
                    BaseController.sounds.playButtonSound();
                    Reveal(); // Third segment
                    MoveMenu.setVisible(false);
                    cooldown = true;
                    PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
                    delay.setOnFinished(e -> cooldown = false);
                    delay.play();
                } else {
                    BaseController.sounds.playButtonSound();
                    Rotate(); // Bottom segment
                    MoveMenu.setVisible(false);
                    cooldown = true;
                    PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
                    delay.setOnFinished(e -> cooldown = false);
                    delay.play();
                }
            }
        });
    }
    private void Shuffle() {
        System.out.println("Shuffle method called");
    }

    private void Bottom() {
        System.out.println("Bottom method called");
    }

    private void Random() {
        System.out.println("Random method called");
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
