package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import uk.ac.aber.dcs.gp16.System.Application;

public class CardDesignsMenuController implements SceneController{
    private SceneManager sceneManager;
    private Application app;
    @FXML
    public void initialize() {
        app = Application.getInstance(); // Get the application instance
        if (app != null) {
            sceneManager = app.getSceneManager(); // Get SceneManager from Application
        }
    }

    // Set the SceneManager instance from the main app
    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

}
