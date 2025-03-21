package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import uk.ac.aber.dcs.gp16.System.GameSetup;

import java.io.IOException;

public class SceneManager {
    private Stage stage;
    private GameSetup gameSetup;

    public SceneManager(Stage stage, GameSetup gameSetup) {
        this.stage = stage;
        this.gameSetup = gameSetup;
    }

    public void changeScene(String fxmlFile) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/FXML/" + fxmlFile));
            Parent root = fxmlLoader.load();

            // Get the controller and set both SceneManager and GameSetup
            Object controller = fxmlLoader.getController();
            if (controller instanceof BaseController baseController) {
                baseController.setSceneManager(this); // Set SceneManager
                baseController.setGameSetup(gameSetup); // Set GameSetup
            }
            stage.setTitle("Card Sandbox");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
