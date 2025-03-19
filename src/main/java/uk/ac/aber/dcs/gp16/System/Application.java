package uk.ac.aber.dcs.gp16.System;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import uk.ac.aber.dcs.gp16.UI.MainMenuController;
import uk.ac.aber.dcs.gp16.UI.SceneManager;

import java.io.IOException;

public class Application extends javafx.application.Application {
    GameSetup gameSetup;
    CurrentGame currentGame;

    @Override
    public void start(Stage stage) throws IOException {
        // Create SceneManager instance
        SceneManager sceneManager = new SceneManager(stage);

        // Load the main menu FXML
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/FXML/MainMenu.fxml"));
        Parent root = fxmlLoader.load();

        // Get the controller instance and pass the SceneManager
        MainMenuController controller = fxmlLoader.getController();
        controller.setSceneManager(sceneManager);

        // Set the scene and show the stage
        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Card Sandbox");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}