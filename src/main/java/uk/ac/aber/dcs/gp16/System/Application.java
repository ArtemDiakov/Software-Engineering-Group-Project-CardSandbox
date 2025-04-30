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
    public Settings settings;

    @Override
    public void start(Stage stage) throws IOException {
        gameSetup = new GameSetup();
        sceneManager = new SceneManager(stage, gameSetup);
        settings = new Settings();

        sceneManager.changeScene("MainMenu.fxml");
    }

    public static void main(String[] args) {
        launch();
    }
}

