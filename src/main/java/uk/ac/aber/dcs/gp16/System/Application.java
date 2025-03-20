package uk.ac.aber.dcs.gp16.System;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import uk.ac.aber.dcs.gp16.UI.MainMenuController;
import uk.ac.aber.dcs.gp16.UI.SceneManager;

import java.io.IOException;

public class Application extends javafx.application.Application {
    private static Application instance; // Static reference to application instance
    private SceneManager sceneManager;

    public GameSetup gameSetup;
    public CurrentGame currentGame;

    @Override
    public void start(Stage stage) throws IOException {
        instance = this; // Store the instance reference

        // Create SceneManager instance
        sceneManager = new SceneManager(stage);

        gameSetup = new GameSetup();
        currentGame = new CurrentGame();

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

    public static Application getInstance() {
        return instance;
    }

    public SceneManager getSceneManager() {
        return sceneManager;
    }

    public static void main(String[] args) {
        launch();
    }
}
