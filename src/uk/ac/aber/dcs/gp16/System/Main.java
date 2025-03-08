package uk.ac.aber.dcs.gp16.System;

import javafx.application.Application;
import javafx.css.Style;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        String buttonStyle = "-fx-background-color: transparent; -fx-border-color: transparent; -fx-padding: 0;";
        Image playImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/PLAY x4.png");
        Image settingImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/Settings x4.png");
        Image replayImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/Replay x4.png");
        Image exitImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/exit x4.png");
        Image sandboxTitle = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/SANDBOX title x4.png");
        Image cardTitle = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/CARD title x4.png");
        ImageView playimageView = new ImageView(playImage);
        ImageView settingimageView = new ImageView(settingImage);
        ImageView replayimageView = new ImageView(replayImage);
        ImageView exitimageView = new ImageView(exitImage);
        ImageView sandboxtitleView = new ImageView(sandboxTitle);
        ImageView cardtitleView = new ImageView(cardTitle);
        // Create a StackPane (which is essentially an empty container)
        StackPane root = new StackPane();

        // Create a scene with the root pane and set the size
        Scene scene = new Scene(root, 800, 600);

        // Set the title and scene for the stage
        stage.setTitle("Group 16 card game");
        stage.setScene(scene);

        GameSetup gameSetup = new GameSetup();
        CurrentGame currentGame = new CurrentGame(gameSetup, root);// Pass the root background
        Button playButton = new Button("", playimageView);
        Button settingButton = new Button("", settingimageView);
        Button replayButton = new Button("", replayimageView);
        Button exitButton = new Button("", exitimageView);
        playButton.setStyle(buttonStyle);
        settingButton.setStyle(buttonStyle);
        replayButton.setStyle(buttonStyle);
        exitButton.setStyle(buttonStyle);
        playButton.setOnAction(e -> System.out.println("Button clicked!"));
        settingButton.setOnAction(e -> System.out.println("Button clicked!"));
        replayButton.setOnAction(e -> System.out.println("Button clicked!"));
        exitButton.setOnAction(e -> System.out.println("Button clicked!"));
        StackPane.setMargin(sandboxtitleView, new Insets(-300, 0, 0, 0));
        StackPane.setMargin(playButton, new Insets(0, 0, 0, -300));
        StackPane.setMargin(settingButton, new Insets(0, 0, 0, 0));
        StackPane.setMargin(replayButton, new Insets(0, 0, 0, 350));
        StackPane.setMargin(exitButton, new Insets(0, 0, -100, 0));
        StackPane.setMargin(cardtitleView, new Insets(-400, 0, 0, -100));

        // Add the button to the existing layout
        root.getChildren().add(sandboxtitleView);
        root.getChildren().add(playButton);
        root.getChildren().add(settingButton);
        root.getChildren().add(replayButton);
        root.getChildren().add(exitButton);
        root.getChildren().add(cardtitleView);



        // Show the stage
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
