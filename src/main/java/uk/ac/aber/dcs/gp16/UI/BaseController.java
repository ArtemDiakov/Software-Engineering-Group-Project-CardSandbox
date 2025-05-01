package uk.ac.aber.dcs.gp16.UI;

import uk.ac.aber.dcs.gp16.System.Sounds;
import uk.ac.aber.dcs.gp16.System.GameSetup;
import uk.ac.aber.dcs.gp16.System.Settings;
import uk.ac.aber.dcs.gp16.System.GameRecorder;

public class BaseController {
    protected static GameSetup gameSetup;
    protected SceneManager sceneManager;
    protected static Sounds sounds;
    public static DeckGroupController closestDeckController; // I think this is a group of the decks inside the game but im unsure at this time (ewan)

    protected static Settings settings = createDefaultSettings();
    protected static final GameRecorder recorder = new GameRecorder();

    private static Settings createDefaultSettings() {
        Settings s = new Settings();
        s.setMusic(true);
        s.setSfx(true);
        s.setGrid(false);
        s.setRecording(false);
        return s;
    }

    public BaseController() {
        // Only get singleton instance
        sounds = Sounds.getInstance();
        // Optional: start music here if you want it to auto-play once when the app launches
        sounds.playBackgroundMusic();
    }

    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }

    public void setGameSetup(GameSetup gameSetup) {
        BaseController.gameSetup = gameSetup;
    }

    public void setSettings(Settings s) {
        BaseController.settings = s;
        s.setMusic(true);
        s.setSfx(true);
        s.setGrid(false);
        s.setRecording(false);

        // You could dynamically toggle the music here if needed:
        if (s.isMusic()) {
            sounds.playBackgroundMusic();
        } else {
            sounds.stopBackgroundMusic();
        }
    }

    public Sounds getSounds() {
        return sounds;
    }

    public void setSounds(Sounds s) {
        BaseController.sounds = s;
    }
}
