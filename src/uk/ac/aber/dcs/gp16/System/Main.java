package uk.ac.aber.dcs.gp16.System;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        // Create a StackPane (which is essentially an empty container)
        StackPane root = new StackPane();

        // Create a scene with the root pane and set the size
        Scene scene = new Scene(root, 800, 600);

        // Set the title and scene for the stage
        stage.setTitle("Group 16 card game");
        stage.setScene(scene);

        GameSetup gameSetup = new GameSetup();
        CurrentGame currentGame = new CurrentGame(gameSetup, root); // Pass the root background



        // Show the stage
        stage.show();

    }

    public static void main(String[] args) {

        launch(args);
    }
}
