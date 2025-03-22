package uk.ac.aber.dcs.gp16.UI;

import uk.ac.aber.dcs.gp16.System.GameSetup;

public class BaseController {
    protected static GameSetup gameSetup;
    protected SceneManager sceneManager; // Now every controller has access to sceneManager

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    // Method to set the GameSetup
    public void setGameSetup(GameSetup gameSetup) {
        this.gameSetup = gameSetup;
    }
}