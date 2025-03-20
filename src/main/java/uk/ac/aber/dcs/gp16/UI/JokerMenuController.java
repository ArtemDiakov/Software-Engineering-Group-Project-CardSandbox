package uk.ac.aber.dcs.gp16.UI;

import javafx.fxml.FXML;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import uk.ac.aber.dcs.gp16.System.Application;

public class JokerMenuController implements SceneController {
    private SceneManager sceneManager;
    private Application app;

    @Override
    public void setSceneManager(SceneManager sceneManager) {
        this.sceneManager = sceneManager;
    }


    @FXML
    private ImageView thumbImageView; // This is the image that represents the slider thumb.
    @FXML
    private ImageView trackImageView;
    @FXML
    private ImageView thumbImageView1; // This is the image that represents the slider thumb.
    @FXML
    private ImageView trackImageView1;// This is the image representing the slider track.
    @FXML
    private ImageView deck1;
    @FXML
    private ImageView deck2;
    @FXML
    private ImageView deck3;
    @FXML
    private ImageView deck4;
    @FXML
    private ImageView joker0;
    @FXML
    private ImageView joker1;
    @FXML
    private ImageView joker2;
    @FXML
    private ImageView joker3;
    @FXML
    private ImageView joker4;
    @FXML
    private ImageView joker5;
    @FXML
    private ImageView joker6;

    public int CurrentDecks;
    public int CurrentJokers;

    @FXML
    public void initialize() {
        app = Application.getInstance(); // Get the application instance
        if (app != null) {
            sceneManager = app.getSceneManager(); // Get SceneManager from Application
        }

        CurrentDecks = 1;
        deck2.setVisible(false);
        deck3.setVisible(false);
        deck4.setVisible(false);
        CurrentJokers = 0;
        joker1.setVisible(false);
        joker2.setVisible(false);
        joker3.setVisible(false);
        joker4.setVisible(false);
        joker5.setVisible(false);
        joker6.setVisible(false);
    }

    public int getDeckSliderValue(){
        return CurrentDecks;
    }

    public int getJokerSliderValue(){
        return CurrentJokers;
    }

    // This method will be called when the slider is dragged.
    @FXML
    public void SliderDragged(MouseEvent event) {

        // Get mouse position relative to the track, not the thumb
        double mouseX = event.getSceneX() - trackImageView.localToScene(0, 0).getX();

        // Calculate new thumb position (center the thumb on the mouse)
        double newThumbX = mouseX - (thumbImageView.getFitWidth() / 2);

        // Restrict movement within track bounds
        double minX = 0;
        double maxX = 415;

        if (newThumbX < minX) {
            newThumbX = minX; // Prevent going too far left
        }
        if (newThumbX > maxX) {
            newThumbX = maxX; // Prevent going too far right
        }

        // Move the thumb smoothly
        thumbImageView.setTranslateX(newThumbX);

        if(newThumbX < 100){
            deck1.setVisible(true);
            deck2.setVisible(false);
            deck3.setVisible(false);
            deck4.setVisible(false);
            CurrentDecks = 1;
        }
        if(newThumbX > 100 && newThumbX < 200){
            deck1.setVisible(false);
            deck2.setVisible(true);
            deck3.setVisible(false);
            deck4.setVisible(false);
            CurrentDecks = 2;
        }
        if(newThumbX > 200 && newThumbX < 300){
            deck1.setVisible(false);
            deck2.setVisible(false);
            deck3.setVisible(true);
            deck4.setVisible(false);
            CurrentDecks = 3;
        }
        if(newThumbX > 300){
            deck1.setVisible(false);
            deck2.setVisible(false);
            deck3.setVisible(false);
            deck4.setVisible(true);
            CurrentDecks = 4;
        }
    }
    @FXML
    public void JokerSliderDragged(MouseEvent event) {
        // Get mouse position relative to the track, not the thumb
        double mouseX = event.getSceneX() - trackImageView1.localToScene(0, 0).getX();

        // Calculate new thumb position (center the thumb on the mouse)
        double newThumbX = mouseX - (thumbImageView1.getFitWidth() / 2);

        // Restrict movement within track bounds
        double minX = 0;
        double maxX = 415;

        if (newThumbX < minX) {
            newThumbX = minX; // Prevent going too far left
        }
        if (newThumbX > maxX) {
            newThumbX = maxX; // Prevent going too far right
        }

        // Move the thumb smoothly
        thumbImageView1.setTranslateX(newThumbX);

        // Determine which joker should be visible (each step is 60px)
        if(newThumbX < 60){
            joker0.setVisible(true);
            joker1.setVisible(false);
            joker2.setVisible(false);
            joker3.setVisible(false);
            joker4.setVisible(false);
            joker5.setVisible(false);
            joker6.setVisible(false);
            CurrentJokers = 0;
        }
        if(newThumbX >= 60 && newThumbX < 120){
            joker0.setVisible(false);
            joker1.setVisible(true);
            joker2.setVisible(false);
            joker3.setVisible(false);
            joker4.setVisible(false);
            joker5.setVisible(false);
            joker6.setVisible(false);
            CurrentJokers = 1;
        }
        if(newThumbX >= 120 && newThumbX < 180){
            joker0.setVisible(false);
            joker1.setVisible(false);
            joker2.setVisible(true);
            joker3.setVisible(false);
            joker4.setVisible(false);
            joker5.setVisible(false);
            joker6.setVisible(false);
            CurrentJokers = 2;
        }
        if(newThumbX >= 180 && newThumbX < 240){
            joker0.setVisible(false);
            joker1.setVisible(false);
            joker2.setVisible(false);
            joker3.setVisible(true);
            joker4.setVisible(false);
            joker5.setVisible(false);
            joker6.setVisible(false);
            CurrentJokers = 3;
        }
        if(newThumbX >= 240 && newThumbX < 300){
            joker0.setVisible(false);
            joker1.setVisible(false);
            joker2.setVisible(false);
            joker3.setVisible(false);
            joker4.setVisible(true);
            joker5.setVisible(false);
            joker6.setVisible(false);
            CurrentJokers = 4;
        }
        if(newThumbX >= 300 && newThumbX < 360){
            joker0.setVisible(false);
            joker1.setVisible(false);
            joker2.setVisible(false);
            joker3.setVisible(false);
            joker4.setVisible(false);
            joker5.setVisible(true);
            joker6.setVisible(false);
            CurrentJokers = 5;
        }
        if(newThumbX > 360){
            joker0.setVisible(false);
            joker1.setVisible(false);
            joker2.setVisible(false);
            joker3.setVisible(false);
            joker4.setVisible(false);
            joker5.setVisible(false);
            joker6.setVisible(true);
            CurrentJokers = 6;
        }
    }
    @FXML
    private void ContinueButtonClicked() {
        app.gameSetup.setNumberOfJokers(CurrentJokers);
        app.gameSetup.setNumberOfDecks(CurrentDecks);
        sceneManager.changeScene("CardDesignsMenu.fxml");
    }

    @FXML
    public void MenuButtonClicked() {
        sceneManager.changeScene("MainMenu.fxml");
    }
}
