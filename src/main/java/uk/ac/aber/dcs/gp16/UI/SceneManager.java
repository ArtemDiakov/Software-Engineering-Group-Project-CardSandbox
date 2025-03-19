package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {
    private Stage stage;

    public SceneManager(Stage stage) {
        this.stage = stage;
    }

    public void changeScene(String fxmlFile) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/FXML/" + fxmlFile));
            Parent root = fxmlLoader.load();

            // Get the controller and set the SceneManager automatically if applicable
            Object controller = fxmlLoader.getController();
            if (controller instanceof SceneController) {
                ((SceneController) controller).setSceneManager(this);
            }

            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
