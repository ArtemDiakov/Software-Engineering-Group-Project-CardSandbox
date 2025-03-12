package uk.ac.aber.dcs.gp16.System;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.text.Text;

import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        GameSetup gameSetup = new GameSetup();

        //Default button style added as a string variable
        String buttonStyle = "-fx-background-color: transparent; -fx-border-color: transparent; -fx-padding: 0;";

        //Images initialized with source root paths
        //Main Menu
        Image playImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/PLAY x4.png");
        Image settingImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/Settings x4.png");
        Image replayImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/Replay x4.png");
        Image exitImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/exit x4.png");
        Image sandboxTitle = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/SANDBOX title x4.png");
        Image cardTitle = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/CARD title x4.png");
        //Settings Menu
        Image settingTitle = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/titles/Settings x4.png");
        //Joker Menu
        Image zeroImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/0 x4.png");
        Image oneImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/1 x4.png");
        Image twoImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/2 x4.png");
        Image threeImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/3 x4.png");
        Image fourImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/4 x4.png");
        Image fiveImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/5 x4.png");
        Image sixImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/6 x4.png");
        Image frameImage = new Image("uk/ac/aber/dcs/gp16/UI/numbers and frame/frame x4.png");

        Image decksImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/Decks x4.png");
        Image jokersImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/Jokers x4.png");
        Image continueImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/continue x4.png");
        Image menuImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/menu x4.png");
        //Card Settings Menu
        Image cardsettingsTitle = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Card Designs x4.png");
        AtomicReference<Image> cardsbackdisplay = new AtomicReference<>(gameSetup.getCardsBack());
        Image cardbackTitle = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Back x4.png");
        Image settingsButtonImage = new Image("uk/ac/aber/dcs/gp16/UI/menu titles/Settings x4.png");
        Image continuedefButtonImage = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Continue with Default x4.png");
        Image cardsfrontdisplay = new Image("uk/ac/aber/dcs/gp16/UI/NewCards/DefaultStyle/2 of Clubs.png");
        Image cardsfrontTitle = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Front x4.png");
        //Back Upload Menu
        Image uploadBack = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Upload design x4.png");
        Image restoreBack = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Restore_Cardfaces_x4.png");
        //Front Choice Menu
        Image setspec = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Set_Specific_Cardface_x4.png");
        Image setall = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Set_All_Cardfaces_x4.png");
        Image restore = new Image("uk/ac/aber/dcs/gp16/UI/settings buttons/CardFace Menus/Restore_Cardfaces_x4.png");
        //Front Upload Menu
        //Background Upload Menu

        //Main Game

        //Imageview initialized to make buttons and images viewable and addable to scene
        //Main Menu
        ImageView playimageView = new ImageView(playImage);
        ImageView settingimageView = new ImageView(settingImage);
        ImageView replayimageView = new ImageView(replayImage);
        ImageView exitimageView = new ImageView(exitImage);
        ImageView sandboxtitleView = new ImageView(sandboxTitle);
        ImageView cardtitleView = new ImageView(cardTitle);
        //Settings Menu
        ImageView settingtitleView = new ImageView(settingTitle);
        ImageView settingsexitButtonView = new ImageView(exitImage);
        //Joker Menu
        ImageView numOfDecksFrameView = new ImageView(frameImage);
        ImageView numOfJokersFrameView = new ImageView(frameImage);
        ImageView numOfDecksView = new ImageView(oneImage);
        ImageView numOfJokersView = new ImageView(zeroImage);
        ImageView decksImageView = new ImageView(decksImage);
        ImageView jokersImageView = new ImageView(jokersImage);
        ImageView continueButtonView = new ImageView(continueImage);
        ImageView menuButtonView = new ImageView(menuImage);
        //Card Settings Menu
        ImageView cardsettingstitleView = new ImageView(cardsettingsTitle);
        final ImageView[] cardbackdisplayView = {new ImageView(cardsbackdisplay.get())};
            //Resizing of image
        cardbackdisplayView[0].setFitWidth(cardsbackdisplay.get().getWidth() * 4);
        cardbackdisplayView[0].setFitHeight(cardsbackdisplay.get().getHeight() * 4);
        ImageView cardbacktitleView = new ImageView(cardbackTitle);
        ImageView settingsbuttonView = new ImageView(settingsButtonImage);
        ImageView frontsettingsbuttonView = new ImageView(settingsButtonImage);
        ImageView continuedefbuttonView = new ImageView(continuedefButtonImage);
        ImageView cardfrontdisplayView = new ImageView(cardsfrontdisplay);
        cardfrontdisplayView.setFitWidth(cardsbackdisplay.get().getWidth() * 4);
        cardfrontdisplayView.setFitHeight(cardsbackdisplay.get().getHeight() * 4);
        ImageView cardfrontTitleView = new ImageView(cardsfrontTitle);
        //Back upload Menu
        ImageView uploadbackView = new ImageView(uploadBack);
        ImageView restoreBackView = new ImageView(restoreBack);
        //Front Choice Menu
        ImageView setspecView = new ImageView(setspec);
        ImageView setallView = new ImageView(setall);
        ImageView restoreView = new ImageView(restore);
        ImageView frontchoiceexitView = new ImageView(exitImage);
        //Front Upload Menu
        //Background Upload Menu
        //Main Game

        // Create a StackPane (which is essentially an empty container)
        StackPane menuRoot = new StackPane();
        StackPane settingsRoot = new StackPane();
        StackPane jokerRoot = new StackPane();
        StackPane cardsettingsRoot = new StackPane();
        StackPane backuploadRoot = new StackPane();
        StackPane frontchoiceRoot = new StackPane();
        StackPane backgrounduploadRoot = new StackPane();
        StackPane mainGameRoot = new StackPane();

        // Create a scene with the root pane and set the size
        Scene menuScene = new Scene(menuRoot, 800, 600);
        Scene settingsScene = new Scene(settingsRoot, 800, 600);
        Scene jokerScene = new Scene(jokerRoot, 800, 600);
        jokerScene.getStylesheets().add(getClass().getResource("../UI/joker.css").toExternalForm());
        Scene cardsettingsScene = new Scene(cardsettingsRoot, 800, 600);
        Scene blackuploadScene = new Scene(backuploadRoot, 800, 600);
        Scene frontchoiceScene = new Scene(frontchoiceRoot,800,600);
        Scene backgrounduploadScene = new Scene(backgrounduploadRoot, 800, 600);
        Scene mainGameScene = new Scene(mainGameRoot);

        // Set the title and scene for the stage
        stage.setTitle("Group 16 card game");
        stage.setScene(menuScene);

        // Initialize background
        CurrentGame currentGame = new CurrentGame(menuRoot); // Pass the root background
        Image backgroundImage = currentGame.getBackground();// Get the background image
        // Create the BackgroundImage object, and set parameters correctly
        BackgroundImage backgroundImage1 = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,  // Do not repeat the image horizontally
                BackgroundRepeat.NO_REPEAT,  // Do not repeat the image vertically
                null, // Position can be left as null for default behavior
                new BackgroundSize(1, 1, true, true, false, false) // Auto resize the image
        );
        // Create the Background object using the BackgroundImage
        Background background1 = new Background(backgroundImage1);
        // Set the background to the different roots
        jokerRoot.setBackground(background1);
        menuRoot.setBackground(background1);
        settingsRoot.setBackground(background1);
        cardsettingsRoot.setBackground(background1);
        backuploadRoot.setBackground(background1);
        frontchoiceRoot.setBackground(background1);
        backgrounduploadRoot.setBackground(background1);
        mainGameRoot.setBackground(background1);



        //Buttons created with images
        //Main Menu
        Button playButton = new Button("", playimageView);
        Button settingButton = new Button("", settingimageView);
        Button replayButton = new Button("", replayimageView);
        Button exitButton = new Button("", exitimageView);
        //Settings Menu
        Button settingsexitButton = new Button("", settingsexitButtonView);
        //Joker Menu
        Button continueButton = new Button("", continueButtonView);
        Button menuButton = new Button("", menuButtonView);
        Slider slDecks = new Slider(1,4,1);
        Slider slJokers = new Slider(0,6,0);
        VBox DecksLayout = new VBox();
        DecksLayout.getChildren().setAll(slDecks);
        VBox JokersLayout = new VBox();
        JokersLayout.getChildren().setAll(slJokers);
        //Card Settings Menu
        Button backsettingsButton = new Button("", settingsbuttonView);
        Button continuedefButton = new Button("", continuedefbuttonView);
        Button frontsettingsButton = new Button("", frontsettingsbuttonView);
        //Back Upload Menu
        Button uploadbackButton = new Button("", uploadbackView);
        Button uploadexitButton = new Button("", settingsexitButtonView);
        Button restoreBackButton = new Button("", restoreBackView);
        //Front Choice Menu
        Button setallButton = new Button("", setallView);
        Button setspecButton = new Button("", setspecView);
        Button restorefrontButton = new Button("", restoreView);
        Button frontchoiceExit = new Button("", frontchoiceexitView);
        //Front Upload Menu
        //Background Upload Menu
        Button continuebackgroundButton = new Button("", continueButtonView);
        //Main Game

        //Setting style to remove default padding etc
        //Main Menu
        playButton.setStyle(buttonStyle);
        settingButton.setStyle(buttonStyle);
        replayButton.setStyle(buttonStyle);
        exitButton.setStyle(buttonStyle);
        //Settings Menu
        settingsexitButton.setStyle(buttonStyle);
        //Joker Menu
        continueButton.setStyle(buttonStyle);
        menuButton.setStyle(buttonStyle);
        //Card Settings Menu
        backsettingsButton.setStyle(buttonStyle);
        continuedefButton.setStyle(buttonStyle);
        frontsettingsButton.setStyle(buttonStyle);
        //Back Upload Menu
        uploadbackButton.setStyle(buttonStyle);
        uploadexitButton.setStyle(buttonStyle);
        restoreBackButton.setStyle(buttonStyle);
        //Front Choice Menu
        setallButton.setStyle(buttonStyle);
        setspecButton.setStyle(buttonStyle);
        restorefrontButton.setStyle(buttonStyle);
        frontchoiceExit.setStyle(buttonStyle);
        //Front Upload Menu
        //Background Upload Menu
        continuebackgroundButton.setStyle(buttonStyle);
        //Main Game

        //Functionality for the buttons(Ones in progress just print "Button Clicked!" into the terminal)
        //Main Menu
        playButton.setOnAction(e -> {
            stage.setScene(jokerScene);
        });
        settingButton.setOnAction(e -> {
            stage.setScene(settingsScene);
        });
        replayButton.setOnAction(e -> System.out.println("Button clicked!"));
        exitButton.setOnAction(e -> {
            //Exits application both on platform and system
            Platform.exit();
            System.exit(0);});
        //Settings Menu
        settingsexitButton.setOnAction(e -> {
            stage.setScene(menuScene);
        });
        //Joker Menu
        continueButton.setOnAction(e -> {
            stage.setScene(cardsettingsScene);
            cardsettingsRoot.getChildren().add(cardbackdisplayView[0]);
            gameSetup.setNumberOfDecks((int) slDecks.getValue());
            gameSetup.setNumberOfJokers((int) slJokers.getValue());
            System.out.println("Current decks:"+ gameSetup.getCurrentDecks());
            System.out.println("Current Jokers:"+ gameSetup.getCurrentJokers());
        });
        menuButton.setOnAction(e -> {
            stage.setScene(menuScene);});
        slDecks.valueProperty().addListener(new ChangeListener<Number>() {
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                slDecks.setValue(newValue.intValue());
                switch(newValue.intValue()) {
                    case 1:
                        numOfDecksView.setImage(oneImage);
                        break;
                    case 2:
                        numOfDecksView.setImage(twoImage);
                        break;
                    case 3:
                        numOfDecksView.setImage(threeImage);
                        break;
                    case 4:
                        numOfDecksView.setImage(fourImage);
                        break;
                    default:
                        System.out.println("Invalid deck number!");
                }
            }
        });
        slJokers.valueProperty().addListener(new ChangeListener<Number>() {
            public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                slJokers.setValue(newValue.intValue());
                switch(newValue.intValue()) {
                    case 0:
                        numOfJokersView.setImage(zeroImage);
                        break;
                    case 1:
                        numOfJokersView.setImage(oneImage);
                        break;
                    case 2:
                        numOfJokersView.setImage(twoImage);
                        break;
                    case 3:
                        numOfJokersView.setImage(threeImage);
                        break;
                    case 4:
                        numOfJokersView.setImage(fourImage);
                        break;
                    case 5:
                        numOfJokersView.setImage(fiveImage);
                        break;
                    case 6:
                        numOfJokersView.setImage(sixImage);
                        break;
                    default:
                        System.out.println("Invalid joker number!");
                }
            }
        });
        //Card Settings
        backsettingsButton.setOnAction(e -> {
            stage.setScene(blackuploadScene);
            backuploadRoot.getChildren().add(cardbackdisplayView[0]);
        });
        frontsettingsButton.setOnAction(e -> {
            stage.setScene(frontchoiceScene);
        });
        continuedefButton.setOnAction(e -> {
            stage.setScene(backgrounduploadScene);
        });
        //Upload Back Menu
        uploadbackButton.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select a new card back");
            File file = fileChooser.showOpenDialog(null);  // <- 'file' is mutable

            if (file != null) {
                Image newCardImage = new Image(file.toURI().toString());
                gameSetup.setCardsBack(newCardImage);
                cardbackdisplayView[0] = new ImageView(newCardImage);
                cardbackdisplayView[0].setFitWidth(168);
                cardbackdisplayView[0].setFitHeight(240);
                cardbackdisplayView[0].setPreserveRatio(false);
                cardsettingsRoot.getChildren().remove(cardbackdisplayView[0]);
                backuploadRoot.getChildren().remove(cardbackdisplayView[0]);
                StackPane.setMargin(cardbackdisplayView[0], new Insets(0, 300, 0, 0));
                cardsettingsRoot.getChildren().add(cardbackdisplayView[0]);
                backuploadRoot.getChildren().add(cardbackdisplayView[0]);
            }
        });
        uploadexitButton.setOnAction(e -> {
            stage.setScene(cardsettingsScene);
            cardsettingsRoot.getChildren().add(cardbackdisplayView[0]);
        });
        restoreBackButton.setOnAction(e -> {
            backuploadRoot.getChildren().remove(cardbackdisplayView[0]);
            gameSetup.resetcardBack();
            cardbackdisplayView[0] = new ImageView(gameSetup.getCardsBack());
            cardbackdisplayView[0].setFitWidth(cardsbackdisplay.get().getWidth() * 4);
            cardbackdisplayView[0].setFitHeight(cardsbackdisplay.get().getHeight() * 4);
            StackPane.setMargin(cardbackdisplayView[0], new Insets(0, 300, 0, 0));
            backuploadRoot.getChildren().add(cardbackdisplayView[0]);
        });
        //Front Choice Menu
        setallButton.setOnAction(e -> System.out.println("Button clicked!"));
        setspecButton.setOnAction(e -> System.out.println("Button clicked!"));
        restorefrontButton.setOnAction(e -> System.out.println("Button clicked!"));
        frontchoiceExit.setOnAction(e -> {
            stage.setScene(cardsettingsScene);
        });
        //Front Upload Menu
        //Background Upload Menu
        continuebackgroundButton.setOnAction(e -> {
            stage.setScene(mainGameScene);

            gameSetup.startGame();
            currentGame.CurrentGameRender(gameSetup, menuRoot);
            System.out.println("Pressed button to create game");
        });
        //Main Game

        //Setting positions in the scene
        //Main Menu
        StackPane.setMargin(sandboxtitleView, new Insets(-300, 0, 0, 0));
        StackPane.setMargin(playButton, new Insets(0, 0, 0, -300));
        StackPane.setMargin(settingButton, new Insets(0, 0, 0, 0));
        StackPane.setMargin(replayButton, new Insets(0, 0, 0, 350));
        StackPane.setMargin(exitButton, new Insets(0, 0, -100, 0));
        StackPane.setMargin(cardtitleView, new Insets(-382, 0, 0, -100));
        //Settings Menu
        StackPane.setMargin(settingtitleView, new Insets(-500, 0, 0, 0));
        StackPane.setMargin(settingsexitButton, new Insets(500, -600, 0, 0));
        //Joker Menu
        StackPane.setMargin(numOfDecksFrameView, new Insets(0, 475, 150, 0));
        StackPane.setMargin(numOfJokersFrameView, new Insets(100, 475, 0, 0));
        StackPane.setMargin(numOfDecksView, new Insets(0, 475, 150, 0));
        StackPane.setMargin(numOfJokersView, new Insets(100, 475, 0, 0));
        StackPane.setMargin(decksImageView, new Insets(0, 600, 260, 335));
        StackPane.setMargin(jokersImageView, new Insets(0, 600, 10, 400));
        StackPane.setMargin(continueButton, new Insets(500, -600, 0, 0));
        StackPane.setMargin(menuButton, new Insets(500, 600, 0, 0));
        StackPane.setMargin(slDecks, new Insets(0, 200, 150, 200));
        StackPane.setMargin(slJokers, new Insets(100, 200, 0, 200));
        //Card Settings Menu
        StackPane.setMargin(cardsettingstitleView, new Insets(-500, 500, 0, 0));
        StackPane.setMargin(cardbackdisplayView[0], new Insets(0, 300, 0, 0));
        StackPane.setMargin(cardbacktitleView, new Insets(-300, 300, 0, 0));
        StackPane.setMargin(cardfrontTitleView, new Insets(-300, -300, 0, 0));
        StackPane.setMargin(backsettingsButton, new Insets(300, 300, 0, 0));
        StackPane.setMargin(frontsettingsButton, new Insets(300, -300, 0, 0));
        StackPane.setMargin(continuedefButton, new Insets(500, -500, 0 ,0));
        StackPane.setMargin(cardfrontdisplayView, new Insets(0, -300, 0, 0));
        //Back Upload Menu
        StackPane.setMargin(uploadbackButton, new Insets(0, -50, 0, 0));
        StackPane.setMargin(uploadexitButton, new Insets(500, 600, 0 ,0));
        StackPane.setMargin(restoreBackButton, new Insets(200, -80,0,0));
        //Front Choice Menu
        StackPane.setMargin(setallButton, new Insets(0, 0, 0, 0));
        StackPane.setMargin(setspecButton, new Insets(-200, 0, 0, 0));
        StackPane.setMargin(restorefrontButton, new Insets(200, 0, 0, 0));
        StackPane.setMargin(frontchoiceExit, new Insets(500, 600, 0, 0));
        //Front Upload Menu
        //Background Upload Menu
        StackPane.setMargin(continuebackgroundButton, new Insets(500, -600, 0, 0));
        //Main Game

        // Add the button to the existing scene
        //Main Menu
        menuRoot.getChildren().add(sandboxtitleView);
        menuRoot.getChildren().add(playButton);
        menuRoot.getChildren().add(settingButton);
        menuRoot.getChildren().add(replayButton);
        menuRoot.getChildren().add(exitButton);
        menuRoot.getChildren().add(cardtitleView);
        //Settings
        settingsRoot.getChildren().add(settingtitleView);
        settingsRoot.getChildren().add(settingsexitButton);
        //Joker Menu
        jokerRoot.getChildren().add(numOfDecksFrameView);
        jokerRoot.getChildren().add(numOfJokersFrameView);
        jokerRoot.getChildren().add(numOfDecksView);
        jokerRoot.getChildren().add(numOfJokersView);
        jokerRoot.getChildren().add(decksImageView);
        jokerRoot.getChildren().add(jokersImageView);
        jokerRoot.getChildren().add(continueButton);
        jokerRoot.getChildren().add(menuButton);
        jokerRoot.getChildren().add(slDecks);
        jokerRoot.getChildren().add(slJokers);
        //Card Settings Menu
        cardsettingsRoot.getChildren().add(cardsettingstitleView);
        cardsettingsRoot.getChildren().add(cardbackdisplayView[0]);
        cardsettingsRoot.getChildren().add(cardbacktitleView);
        cardsettingsRoot.getChildren().add(cardfrontTitleView);
        cardsettingsRoot.getChildren().add(backsettingsButton);
        cardsettingsRoot.getChildren().add(frontsettingsButton);
        cardsettingsRoot.getChildren().add(continuedefButton);
        cardsettingsRoot.getChildren().add(cardfrontdisplayView);
        //Back Upload Menu
        backuploadRoot.getChildren().add(uploadbackButton);
        backuploadRoot.getChildren().add(cardbackdisplayView[0]);
        backuploadRoot.getChildren().add(uploadexitButton);
        backuploadRoot.getChildren().add(restoreBackButton);
        //Front Choice Menu
        frontchoiceRoot.getChildren().add(setallButton);
        frontchoiceRoot.getChildren().add(setspecButton);
        frontchoiceRoot.getChildren().add(restorefrontButton);
        frontchoiceRoot.getChildren().add(frontchoiceExit);
        //Front Upload Menu
        //Background Upload Menu
        backgrounduploadRoot.getChildren().add(continuebackgroundButton);
        //Main Game

        // Show the stage
        stage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
