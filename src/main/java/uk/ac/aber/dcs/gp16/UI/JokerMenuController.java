package uk.ac.aber.dcs.gp16.UI;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class JokerMenuController extends BaseController {

    @FXML
    private Slider slDecks;

    @FXML
    private ImageView decksNum;

    @FXML
    private Slider slJokers;

    @FXML
    private ImageView jokersNum;
    @FXML
    private ImageView Background;

    Image zeroImage = new Image(getClass().getResourceAsStream("/ASSETS/numbers and frame/0HighRes.png"));
    Image oneImage = new Image(getClass().getResourceAsStream("/ASSETS/numbers and frame/1HighRes.png"));
    Image twoImage = new Image(getClass().getResourceAsStream("/ASSETS/numbers and frame/2HighRes.png"));
    Image threeImage = new Image(getClass().getResourceAsStream("/ASSETS/numbers and frame/3HighRes.png"));
    Image fourImage = new Image(getClass().getResourceAsStream("/ASSETS/numbers and frame/4HighRes.png"));
    Image fiveImage = new Image(getClass().getResourceAsStream("/ASSETS/numbers and frame/5HighRes.png"));
    Image sixImage = new Image(getClass().getResourceAsStream("/ASSETS/numbers and frame/6HighRes.png"));

    public void initialize() {
        Background.setImage(BaseController.gameSetup.getBackground());
        slDecks.valueProperty().addListener((observableValue, oldValue, newValue) -> {
            slDecks.setValue(newValue.intValue());
            switch (newValue.intValue()) {
                case 1:
                    decksNum.setImage(oneImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 2:
                    decksNum.setImage(twoImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 3:
                    decksNum.setImage(threeImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 4:
                    decksNum.setImage(fourImage);
                    sounds.playSliderSoundEffect();
                    break;
                default:
                    System.out.println("Invalid deck number!");
            }
        });

        slJokers.valueProperty().addListener((observableValue, oldValue, newValue) -> {
            slJokers.setValue(newValue.intValue());
            switch (newValue.intValue()) {
                case 0:
                    jokersNum.setImage(zeroImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 1:
                    jokersNum.setImage(oneImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 2:
                    jokersNum.setImage(twoImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 3:
                    jokersNum.setImage(threeImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 4:
                    jokersNum.setImage(fourImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 5:
                    jokersNum.setImage(fiveImage);
                    sounds.playSliderSoundEffect();
                    break;
                case 6:
                    jokersNum.setImage(sixImage);
                    sounds.playSliderSoundEffect();
                    break;
                default:
                    System.out.println("Invalid jokers number!");
            }
        });
    }

    // Button click handler
    @FXML
    private void MenuButtonClicked() {
        sounds.playButtonSound();
        sceneManager.changeScene("MainMenu.fxml");
    }

    @FXML
    private void ContinueButtonClicked() {
        sounds.playButtonSound();
        gameSetup.setNumberOfDecks((int) slDecks.getValue());
        gameSetup.setNumberOfJokers((int) slJokers.getValue());
        System.out.println("Current decks:"+ gameSetup.getCurrentDecks());
        System.out.println("Current Jokers:"+ gameSetup.getCurrentJokers());

        sceneManager.changeScene("CardDesignsMenu.fxml");
    }

    @FXML
    private void SettingsButtonClicked() {sceneManager.changeScene("SettingsMenu.fxml"); }
}