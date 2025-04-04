package uk.ac.aber.dcs.gp16.UI;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.File;

public class SpecificMenuController extends BaseController {
    @FXML
    private ImageView Background;
    @FXML
    private ImageView BigDisplay;
    private int FrontId = 0;
    @FXML
    private ImageView CAce;
    @FXML
    private ImageView CTwo;
    @FXML
    private ImageView CThree;
    @FXML
    private ImageView CFour;
    @FXML
    private ImageView CFive;
    @FXML
    private ImageView CSix;
    @FXML
    private ImageView CSeven;
    @FXML
    private ImageView CEight;
    @FXML
    private ImageView CNine;
    @FXML
    private ImageView CTen;
    @FXML
    private ImageView CJack;
    @FXML
    private ImageView CQueen;
    @FXML
    private ImageView CKing;

    @FXML
    private ImageView SAce;
    @FXML
    private ImageView STwo;
    @FXML
    private ImageView SThree;
    @FXML
    private ImageView SFour;
    @FXML
    private ImageView SFive;
    @FXML
    private ImageView SSix;
    @FXML
    private ImageView SSeven;
    @FXML
    private ImageView SEight;
    @FXML
    private ImageView SNine;
    @FXML
    private ImageView STen;
    @FXML
    private ImageView SJack;
    @FXML
    private ImageView SQueen;
    @FXML
    private ImageView SKing;

    @FXML
    private ImageView HAce;
    @FXML
    private ImageView HTwo;
    @FXML
    private ImageView HThree;
    @FXML
    private ImageView HFour;
    @FXML
    private ImageView HFive;
    @FXML
    private ImageView HSix;
    @FXML
    private ImageView HSeven;
    @FXML
    private ImageView HEight;
    @FXML
    private ImageView HNine;
    @FXML
    private ImageView HTen;
    @FXML
    private ImageView HJack;
    @FXML
    private ImageView HQueen;
    @FXML
    private ImageView HKing;

    @FXML
    private ImageView DAce;
    @FXML
    private ImageView DTwo;
    @FXML
    private ImageView DThree;
    @FXML
    private ImageView DFour;
    @FXML
    private ImageView DFive;
    @FXML
    private ImageView DSix;
    @FXML
    private ImageView DSeven;
    @FXML
    private ImageView DEight;
    @FXML
    private ImageView DNine;
    @FXML
    private ImageView DTen;
    @FXML
    private ImageView DJack;
    @FXML
    private ImageView DQueen;
    @FXML
    private ImageView DKing;
    @FXML
    private ImageView InvalidAsset;


    @FXML
    public void ExitPressed() {
        sounds.playButtonSound();
        sceneManager.changeScene("FrontDesignMenu.fxml");
    }

    // This method will be called when the controller is initialized
    public void initialize() {
        InvalidAsset.setVisible(false);
        Background.setImage(BaseController.gameSetup.getBackground());
        BigDisplay.setImage(new Image(getClass().getResource("/ASSETS/NewCards/DefaultStyle/Empty Card.png").toExternalForm()));
        // Clubs (C)
        CAce.setImage(BaseController.gameSetup.getCardFrontByID(26));
        CTwo.setImage(BaseController.gameSetup.getCardFrontByID(27));
        CThree.setImage(BaseController.gameSetup.getCardFrontByID(28));
        CFour.setImage(BaseController.gameSetup.getCardFrontByID(29));
        CFive.setImage(BaseController.gameSetup.getCardFrontByID(30));
        CSix.setImage(BaseController.gameSetup.getCardFrontByID(31));
        CSeven.setImage(BaseController.gameSetup.getCardFrontByID(32));
        CEight.setImage(BaseController.gameSetup.getCardFrontByID(33));
        CNine.setImage(BaseController.gameSetup.getCardFrontByID(34));
        CTen.setImage(BaseController.gameSetup.getCardFrontByID(35));
        CJack.setImage(BaseController.gameSetup.getCardFrontByID(36));
        CQueen.setImage(BaseController.gameSetup.getCardFrontByID(37));
        CKing.setImage(BaseController.gameSetup.getCardFrontByID(38));

// Spades (S)
        SAce.setImage(BaseController.gameSetup.getCardFrontByID(39));
        STwo.setImage(BaseController.gameSetup.getCardFrontByID(40));
        SThree.setImage(BaseController.gameSetup.getCardFrontByID(41));
        SFour.setImage(BaseController.gameSetup.getCardFrontByID(42));
        SFive.setImage(BaseController.gameSetup.getCardFrontByID(43));
        SSix.setImage(BaseController.gameSetup.getCardFrontByID(44));
        SSeven.setImage(BaseController.gameSetup.getCardFrontByID(45));
        SEight.setImage(BaseController.gameSetup.getCardFrontByID(46));
        SNine.setImage(BaseController.gameSetup.getCardFrontByID(47));
        STen.setImage(BaseController.gameSetup.getCardFrontByID(48));
        SJack.setImage(BaseController.gameSetup.getCardFrontByID(49));
        SQueen.setImage(BaseController.gameSetup.getCardFrontByID(50));
        SKing.setImage(BaseController.gameSetup.getCardFrontByID(51));

// Hearts (H)
        HAce.setImage(BaseController.gameSetup.getCardFrontByID(0));
        HTwo.setImage(BaseController.gameSetup.getCardFrontByID(1));
        HThree.setImage(BaseController.gameSetup.getCardFrontByID(2));
        HFour.setImage(BaseController.gameSetup.getCardFrontByID(3));
        HFive.setImage(BaseController.gameSetup.getCardFrontByID(4));
        HSix.setImage(BaseController.gameSetup.getCardFrontByID(5));
        HSeven.setImage(BaseController.gameSetup.getCardFrontByID(6));
        HEight.setImage(BaseController.gameSetup.getCardFrontByID(7));
        HNine.setImage(BaseController.gameSetup.getCardFrontByID(8));
        HTen.setImage(BaseController.gameSetup.getCardFrontByID(9));
        HJack.setImage(BaseController.gameSetup.getCardFrontByID(10));
        HQueen.setImage(BaseController.gameSetup.getCardFrontByID(11));
        HKing.setImage(BaseController.gameSetup.getCardFrontByID(12));

// Diamonds (D)
        DAce.setImage(BaseController.gameSetup.getCardFrontByID(13));
        DTwo.setImage(BaseController.gameSetup.getCardFrontByID(14));
        DThree.setImage(BaseController.gameSetup.getCardFrontByID(15));
        DFour.setImage(BaseController.gameSetup.getCardFrontByID(16));
        DFive.setImage(BaseController.gameSetup.getCardFrontByID(17));
        DSix.setImage(BaseController.gameSetup.getCardFrontByID(18));
        DSeven.setImage(BaseController.gameSetup.getCardFrontByID(19));
        DEight.setImage(BaseController.gameSetup.getCardFrontByID(20));
        DNine.setImage(BaseController.gameSetup.getCardFrontByID(21));
        DTen.setImage(BaseController.gameSetup.getCardFrontByID(22));
        DJack.setImage(BaseController.gameSetup.getCardFrontByID(23));
        DQueen.setImage(BaseController.gameSetup.getCardFrontByID(24));
        DKing.setImage(BaseController.gameSetup.getCardFrontByID(25));

        // Ensure CardLift is called only after the ImageView is fully initialized
        // Clubs
        CardLift(CAce);
        CardLift(CTwo);
        CardLift(CThree);
        CardLift(CFour);
        CardLift(CFive);
        CardLift(CSix);
        CardLift(CSeven);
        CardLift(CEight);
        CardLift(CNine);
        CardLift(CTen);
        CardLift(CJack);
        CardLift(CQueen);
        CardLift(CKing);

// Spades
        CardLift(SAce);
        CardLift(STwo);
        CardLift(SThree);
        CardLift(SFour);
        CardLift(SFive);
        CardLift(SSix);
        CardLift(SSeven);
        CardLift(SEight);
        CardLift(SNine);
        CardLift(STen);
        CardLift(SJack);
        CardLift(SQueen);
        CardLift(SKing);

// Hearts
        CardLift(HAce);
        CardLift(HTwo);
        CardLift(HThree);
        CardLift(HFour);
        CardLift(HFive);
        CardLift(HSix);
        CardLift(HSeven);
        CardLift(HEight);
        CardLift(HNine);
        CardLift(HTen);
        CardLift(HJack);
        CardLift(HQueen);
        CardLift(HKing);

// Diamonds
        CardLift(DAce);
        CardLift(DTwo);
        CardLift(DThree);
        CardLift(DFour);
        CardLift(DFive);
        CardLift(DSix);
        CardLift(DSeven);
        CardLift(DEight);
        CardLift(DNine);
        CardLift(DTen);
        CardLift(DJack);
        CardLift(DQueen);
        CardLift(DKing);
    }

    public void CardLift(ImageView Card) {
        // Store the initial Y position of the card
        double initialTranslateY = Card.getTranslateY();

        // Add a MouseEvent listener to detect when the mouse is over the card
        Card.setOnMouseEntered(event -> {
            Bounds bounds = Card.getBoundsInParent();
            double mouseX = event.getSceneX();
            double mouseY = event.getSceneY();

            // Use contains() to check if the mouse is inside the card's bounds
            if (bounds.contains(mouseX, mouseY)) {
                // Lift the card up when the mouse enters
                Card.setTranslateY(initialTranslateY - 5);
            }
        });

        // Add another listener to return the card to its original position when the mouse leaves
        Card.setOnMouseExited(event -> {
            // Reset the card's position when the mouse exits
            Card.setTranslateY(initialTranslateY);
        });
    }

    // Clubs (C)
    @FXML
    public void CAceClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(26));
        FrontId = 26;
    }
    @FXML
    public void CTwoClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(27));
        FrontId = 27;
    }
    @FXML
    public void CThreeClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(28));
        FrontId = 28;
    }
    @FXML
    public void CFourClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(29));
        FrontId = 29;
    }
    @FXML
    public void CFiveClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(30));
        FrontId = 30;
    }
    @FXML
    public void CSixClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(31));
        FrontId = 31;
    }
    @FXML
    public void CSevenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(32));
        FrontId = 32;
    }
    @FXML
    public void CEightClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(33));
        FrontId = 33;
    }
    @FXML
    public void CNineClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(34));
        FrontId = 34;
    }
    @FXML
    public void CTenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(35));
        FrontId = 35;
    }
    @FXML
    public void CJackClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(36));
        FrontId = 36;
    }
    @FXML
    public void CQueenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(37));
        FrontId = 37;
    }
    @FXML
    public void CKingClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(38));
        FrontId = 38;
    }

    // Spades (S)
    @FXML
    public void SAceClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(39));
        FrontId = 39;
    }
    @FXML
    public void STwoClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(40));
        FrontId = 40;
    }
    @FXML
    public void SThreeClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(41));
        FrontId = 41;
    }
    @FXML
    public void SFourClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(42));
        FrontId = 42;
    }
    @FXML
    public void SFiveClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(43));
        FrontId = 43;
    }
    @FXML
    public void SSixClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(44));
        FrontId = 44;
    }
    @FXML
    public void SSevenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(45));
        FrontId = 45;
    }
    @FXML
    public void SEightClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(46));
        FrontId = 46;
    }
    @FXML
    public void SNineClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(47));
        FrontId = 47;
    }
    @FXML
    public void STenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(48));
        FrontId = 48;
    }
    @FXML
    public void SJackClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(49));
        FrontId = 49;
    }
    @FXML
    public void SQueenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(50));
        FrontId = 50;
    }
    @FXML
    public void SKingClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(51));
        FrontId = 51;
    }

    // Hearts (H)
    @FXML
    public void HAceClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(0));
        FrontId = 0;
    }
    @FXML
    public void HTwoClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(1));
        FrontId = 1;
    }
    @FXML
    public void HThreeClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(2));
        FrontId = 2;
    }
    @FXML
    public void HFourClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(3));
        FrontId = 3;
    }
    @FXML
    public void HFiveClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(4));
        FrontId = 4;
    }
    @FXML
    public void HSixClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(5));
        FrontId = 5;
    }
    @FXML
    public void HSevenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(6));
        FrontId = 6;
    }
    @FXML
    public void HEightClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(7));
        FrontId = 7;
    }
    @FXML
    public void HNineClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(8));
        FrontId = 8;
    }
    @FXML
    public void HTenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(9));
        FrontId = 9;
    }
    @FXML
    public void HJackClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(10));
        FrontId = 10;
    }
    @FXML
    public void HQueenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(11));
        FrontId = 11;
    }
    @FXML
    public void HKingClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(12));
        FrontId = 12;
    }

    // Diamonds (D)
    @FXML
    public void DAceClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(13));
        FrontId = 13;
    }
    @FXML
    public void DTwoClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(14));
        FrontId = 14;
    }
    @FXML
    public void DThreeClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(15));
        FrontId = 15;
    }
    @FXML
    public void DFourClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(16));
        FrontId = 16;
    }
    @FXML
    public void DFiveClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(17));
        FrontId = 17;
    }
    @FXML
    public void DSixClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(18));
        FrontId = 18;
    }
    @FXML
    public void DSevenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(19));
        FrontId = 19;
    }
    @FXML
    public void DEightClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(20));
        FrontId = 20;
    }
    @FXML
    public void DNineClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(21));
        FrontId = 21;
    }
    @FXML
    public void DTenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(22));
        FrontId = 22;
    }
    @FXML
    public void DJackClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(23));
        FrontId = 23;
    }
    @FXML
    public void DQueenClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(24));
        FrontId = 24;
    }
    @FXML
    public void DKingClicked(MouseEvent event) {
        BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(25));
        FrontId = 25;
    }
    @FXML
    public void UploadDesign(){
        sounds.playButtonSound();
        // Create FileChooser
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select an Image");

        // Set file filter (only allow images)
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );

        // Show file chooser
        File selectedFile = fileChooser.showOpenDialog(new Stage());

        if (selectedFile != null) {
            // Convert file to JavaFX Image
            Image image = new Image(selectedFile.toURI().toString());

            if(image.getWidth() > image.getHeight()){
                InvalidAsset.setVisible(true);
                System.out.println("Image is too large.");
                PauseTransition delay = new PauseTransition(Duration.seconds(2));
                delay.setOnFinished(event -> InvalidAsset.setVisible(false));
                delay.play();
            }
            else{
                // Pass image to gameSetup
                BaseController.gameSetup.setCardFrontByID(FrontId, image);
                initialize();
                BigDisplay.setImage(BaseController.gameSetup.getCardFrontByID(FrontId));
            }
        }
    }
}
