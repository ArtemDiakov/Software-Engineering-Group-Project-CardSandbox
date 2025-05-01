package uk.ac.aber.dcs.gp16.UI;

import javafx.animation.PauseTransition;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;
import uk.ac.aber.dcs.gp16.System.Card;
import uk.ac.aber.dcs.gp16.System.CurrentGame;
import uk.ac.aber.dcs.gp16.System.Deck;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CurrentGameMenuController extends BaseController {

    // The menus are on the screen but the menu is controlled from here
    // @FXML menus fx:id name spelt correctly will get that menu
    @FXML
    private ImageView background;
    @FXML
    private ImageView CardFaceMenu;
    @FXML
    private ImageView MoveMenu;
    @FXML
    private ImageView SelectMenu;

    @FXML
    private AnchorPane root;
    private boolean cooldown = false;
    private final CurrentGame currentGame = new CurrentGame();
    DeckGroupController mostRecentlySelectedDeck;

    private boolean isMultiSelectMode = false;
    private Pane fanOutPane = new Pane(); // Container for fan-out cards
    private Map<ImageView, Card> imageViewCardMap = new HashMap<>();
    private boolean isDeckFannedOut = false;
    private DeckGroupController fannedOutDeck = null;

    private Node movingCardNode;
    private double mouseOffsetX;
    private double mouseOffsetY;
    private Card movedCard; // Add this field to store the card being moved



    private List<ImageView> allMenus; // This records all menus

    @FXML
    public void initialize() {
        allMenus = Arrays.asList(MoveMenu, CardFaceMenu, SelectMenu);

        // Initial UI setup
        MoveMenu.setVisible(false);
        CardFaceMenu.setVisible(false);
        SelectMenu.setVisible(false);

        background.setImage(BaseController.gameSetup.getBackground());
        currentGame.CurrentGameRender(BaseController.gameSetup, root);

        root.setOnMouseClicked(this::handleRootMouseClick);
        //root.setOnMouseMoved(this::handleRootMouseMoved);

        // TODO I HAVE TO MOVE THIS
        MoveMenu.setOnMouseClicked(this::handleMoveMenuClick);
        CardFaceMenu.setOnMouseClicked(this::handleCardFaceMenuClick);
        SelectMenu.setOnMouseClicked(this::handleSelectMenuClick);

    }

    private void showFanOutCards(DeckGroupController deckController) {
        Deck deck = deckController.getDeck();
        List<Card> cards = deck.getCards();

        if (fanOutPane != null) {
            root.getChildren().remove(fanOutPane);
        }

        fanOutPane = new Pane();
        fanOutPane.setPickOnBounds(false);

        double cardWidth = 96;
        double cardHeight = 94;
        double overlapX = 25;   // Overlap horizontally
        double overlapY = 30;   // Space vertically between rows
        int cardsPerRow = 29;   // Max cards in each row

        double startX = 20; // Distance from left edge
        double startY = 20; // Distance from top edge

        for (int i = 0; i < cards.size(); i++) {
            Card card = cards.get(i);

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/Card.fxml"));
            StackPane cardPane;
            try {
                cardPane = loader.load();
            } catch (IOException e) {
                System.out.println("Failed to load Card.fxml: " + e.getMessage());
                continue;
            }

            // Determine row and column
            int row = i / cardsPerRow;
            int col = i % cardsPerRow;

            double x = startX + col * overlapX;
            double y = startY + row * overlapY;

            cardPane.setLayoutX(x);
            cardPane.setLayoutY(y);

            fanOutPane.getChildren().add(cardPane);
        }

        deckController.getDeckRoot().setVisible(false);

        // Track fanned-out state
        isDeckFannedOut = true;
        fannedOutDeck = deckController;

        root.getChildren().add(fanOutPane);
    }

    private void collapseFannedOutDeck() {
        if (fanOutPane != null) {
            root.getChildren().remove(fanOutPane); // <== This is what's missing
            fanOutPane = null;
        }

        if (fannedOutDeck != null) {
            fannedOutDeck.getDeckRoot().setVisible(true);
        }

        isDeckFannedOut = false;
        fannedOutDeck = null;
    }

    private void makeMenuAppearButHideTheOthers(ImageView menuToShow, double posToAppearX, double posToAppearY) {
        for (ImageView menu : allMenus) {
            if (menu == menuToShow) {
                menu.setLayoutX(posToAppearX);
                menu.setLayoutY(posToAppearY);
                menu.setVisible(true);
                menu.toFront();  // This ensures the menu appears on top of other elements
            } else {
                menu.setVisible(false);
            }
        }
    }

    private void hideAllMenus() {
        for (ImageView menu : allMenus) {
            menu.setVisible(false);
        }
    }

    private void handleRootMouseClick(MouseEvent event) {
        double offsetY = 0;
        double offsetX = -100;

        javafx.scene.Node clickedNode = event.getPickResult().getIntersectedNode();
        if (clickedNode == null) {
            hideAllMenus();
            if (isDeckFannedOut && fannedOutDeck != null) {
                collapseFannedOutDeck();
            }
            return;
        }

        Object userData = clickedNode.getUserData();

        System.out.println("clickedNode : " + clickedNode);
        System.out.println("userData : " + userData);

        // If clicked inside the fanOutPane, ignore
        if (fanOutPane != null && isDescendantOf(clickedNode, fanOutPane)) {
            return;
        }

        // If the user clicked on a deck
        if ("deckRoot".equals(clickedNode.getId())) {

            // Collapse previously fanned out deck before handling a new one
            if (isDeckFannedOut && fannedOutDeck != null) {
                collapseFannedOutDeck();
            }

            mostRecentlySelectedDeck = (DeckGroupController) userData;

            if (event.getButton() == MouseButton.PRIMARY) {
                System.out.println("The user left clicked a deck");
                makeMenuAppearButHideTheOthers(SelectMenu, BaseController.closestDeckController.Xpos + offsetX, BaseController.closestDeckController.Ypos + offsetY);
            } else {
                System.out.println("The user right clicked a deck");
                makeMenuAppearButHideTheOthers(CardFaceMenu, BaseController.closestDeckController.Xpos + offsetX, BaseController.closestDeckController.Ypos + offsetY);
            }
            return;
        }

        // If the user clicked on one of the menus, do nothing
        if (clickedNode == CardFaceMenu || clickedNode == MoveMenu || clickedNode == SelectMenu) {
            return;
        }

        // Otherwise, clicked somewhere else — hide menus and collapse deck if needed
        hideAllMenus();
        if (isDeckFannedOut && fannedOutDeck != null) {
            collapseFannedOutDeck();
        }
    }


    private boolean isDescendantOf(Node node, Pane potentialParent) {
        while (node != null) {
            if (node == potentialParent) return true;
            node = node.getParent();
        }
        return false;
    }

    private void handleRootMouseMoved(MouseEvent event) {
        double mouseX = event.getSceneX();
        double mouseY = event.getSceneY();
        double threshold = 300;

        double distToCardMenu = Math.hypot(mouseX - CardFaceMenu.getLayoutX(), mouseY - CardFaceMenu.getLayoutY());
        double distToMoveMenu = Math.hypot(mouseX - MoveMenu.getLayoutX(), mouseY - MoveMenu.getLayoutY());

        if (distToCardMenu > threshold) {
            CardFaceMenu.setVisible(false);
            cooldown = false;
        }

        if (distToMoveMenu > threshold) {
            MoveMenu.setVisible(false);
            cooldown = false;
        }
    }

    private void handleMoveMenuClick(MouseEvent event) {
        double clickY = event.getY();
        BaseController.sounds.playButtonSound();

        if (clickY <= 50) {
            if (isMultiSelectMode) {
                //MoveDeck();
            } else {
                MoveTopCard(event);
            }
        } else if (clickY <= 64) {
            if (isMultiSelectMode) {
                //FlipMultiple();
            } else {
                Flip();
            }
        } else if (clickY <= 100) {
            if (isMultiSelectMode) {
                //RevealMultiple();
            } else {
                Reveal();
            }
        } else {
            Rotate(); // Assume rotate works the same in both modes for now
        }

        MoveMenu.setVisible(false);
        cooldown = true;

        PauseTransition delay = new PauseTransition(Duration.seconds(0.25));
        delay.setOnFinished(e -> cooldown = false);
        delay.play();
    }


    private void handleCardFaceMenuClick(MouseEvent event) {
        double clickY = event.getY();
        BaseController.sounds.playButtonSound();

        if (clickY <= 50) {
            Shuffle();
        } else if (clickY <= 64) {
            Bottom();
        } else if (clickY <= 100) {
            Random();
        } else {
            Deal();
        }
    }

    private void handleSelectMenuClick(MouseEvent event) {
        double clickY = event.getY();
        BaseController.sounds.playButtonSound();

        if (clickY <= 70) {
            System.out.println("Select single");
            isMultiSelectMode = false;

            makeMenuAppearButHideTheOthers(MoveMenu, SelectMenu.getLayoutX(), SelectMenu.getLayoutY());
        } else {
            System.out.println("Select multiple");
            isMultiSelectMode = true;

            makeMenuAppearButHideTheOthers(MoveMenu, SelectMenu.getLayoutX(), SelectMenu.getLayoutY());
            showFanOutCards(mostRecentlySelectedDeck); // ← Add this
        }
    }

    private void MoveTopCard(MouseEvent event) {
        System.out.println("MoveTopCard method called");

        // 1) Guard: if no deck selected or deck is empty, do nothing
        if (mostRecentlySelectedDeck == null || mostRecentlySelectedDeck.getDeck().getCards().isEmpty()) {
            System.out.println("Cannot move: deck is empty or not selected!");
            hideAllMenus();  // Optional: hide menus so user sees nothing happened
            return;
        }

        // 2) Now safe to grab the top card
        movedCard = mostRecentlySelectedDeck.getDeck().getTopCard();

        // 3) Create ImageView for the moving card
        Image cardImage = movedCard.getFlip()
                ? movedCard.getCardFront()
                : movedCard.getCardBack();
        movingCardNode = new ImageView(cardImage);
        movingCardNode.setVisible(true);
        movingCardNode.toFront();

        // 4) Position the card at the deck’s location
        double deckSceneX = mostRecentlySelectedDeck.getDeckRoot().localToScene(0, 0).getX();
        double deckSceneY = mostRecentlySelectedDeck.getDeckRoot().localToScene(0, 0).getY();
        movingCardNode.setLayoutX(deckSceneX);
        movingCardNode.setLayoutY(deckSceneY);

        // 5) Add it to the root for dragging
        root.getChildren().add(movingCardNode);

        // 6) Compute mouse offset for smooth dragging
        mouseOffsetX = event.getSceneX() - deckSceneX;
        mouseOffsetY = event.getSceneY() - deckSceneY;

        // 7) Begin drag interactions
        root.setOnMouseMoved(this::handleMouseMoveToMove);
        PauseTransition delay = new PauseTransition(Duration.millis(100));
        delay.setOnFinished(e -> root.setOnMouseClicked(this::handleMouseClickToPlaceTopCard));
        delay.play();

        // 8) Update deck (remove top card and update visuals)
        mostRecentlySelectedDeck.getDeck().removeTopCard();
        mostRecentlySelectedDeck.UpdateDeckVisually(); // Updates the deck’s visual root (the top card)
    }




    private void MoveDeck(MouseEvent event) {
        //this doesnt work properly


        System.out.println("Move method called");

        if (mostRecentlySelectedDeck != null) {
            movingCardNode = mostRecentlySelectedDeck.getDeckRoot();
            movingCardNode.setVisible(true);
            movingCardNode.toFront();

            double cardX = movingCardNode.getLayoutX();
            double cardY = movingCardNode.getLayoutY();

            mouseOffsetX = event.getSceneX() - cardX;
            mouseOffsetY = event.getSceneY() - cardY;

            root.setOnMouseMoved(this::handleMouseMoveToMove);

            // ⏳ Delay the click handler to avoid placing instantly
            PauseTransition delay = new PauseTransition(Duration.millis(100));
            delay.setOnFinished(e -> root.setOnMouseClicked(this::handleMouseClickToPlaceDeck));
            delay.play();
        }
    }

    private void handleMouseClickToPlaceTopCard(MouseEvent event) {
        // Stop following the mouse
        root.setOnMouseMoved(null);
        root.setOnMouseClicked(null); // Remove the placement handler

        // If the card was moved and placed, create a new deck
        if (movingCardNode != null && movedCard != null) { // Ensure movedCard is not null
            // Create a new deck on the board where the user dropped the card
            double dropX = event.getSceneX();
            double dropY = event.getSceneY();

            // Create a new deck and place the card in it
            Deck newDeck = new Deck(dropX, dropY);
            newDeck.addCard(movedCard);  // Add the stored movedCard to the new deck

            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/FXML/DeckGroup.fxml"));
                Pane newDeckPane = loader.load();
                DeckGroupController newDeckController = loader.getController();
                newDeckController.setDeck(newDeck);
                newDeckController.UpdateDeckVisually();

                newDeckPane.setLayoutX(dropX);
                newDeckPane.setLayoutY(dropY);

                // Add the new deck's visual to the root
                root.getChildren().add(newDeckPane);

            } catch (IOException e) {
                System.err.println("Error loading DeckGroup.fxml: " + e.getMessage());
                e.printStackTrace();
            }

            System.out.println("Card placed in a new deck at X: " + dropX + ", Y: " + dropY);

            // Remove the moving card visual completely and ensure it's cleared
            if (movingCardNode != null) {
                root.getChildren().remove(movingCardNode); // Remove the moving card visual
                movingCardNode = null; // Clear the moving card reference
                movedCard = null; // Clear the stored moved card
                System.out.println("Moving card visual removed from root.");
            }
        }

        // Re-enable click handling for deck selection
        root.setOnMouseClicked(this::handleRootMouseClick); // Reattach the root mouse click handler
    }







    private void handleMouseClickToPlaceDeck(MouseEvent event) {
        // Stop following the mouse
        root.setOnMouseMoved(null);
        root.setOnMouseClicked(null); // Remove the placement handler

        // Don't hide the deck, let it stay visible after placing it
        if (movingCardNode != null) {
            movingCardNode.setVisible(true); // Ensure the card is visible after placing it
            movingCardNode = null; // Reset the movingCardNode after placement
        }

        // After placing the deck, re-enable click handling for deck selection
        root.setOnMouseClicked(this::handleRootMouseClick);  // Reattach the root mouse click handler

        System.out.println("Deck placed at X: " + event.getSceneX() + ", Y: " + event.getSceneY());
    }

    private void handleMouseMoveToMove(MouseEvent event) {
        if (movingCardNode != null) {
            double newX = event.getSceneX() - mouseOffsetX;
            double newY = event.getSceneY() - mouseOffsetY;
            movingCardNode.setLayoutX(newX);
            movingCardNode.setLayoutY(newY);
            System.out.println("Moving Deck/card X: " + newX + ", Y: " + newY);
        }
    }


    private void Rotate(){
        System.out.println("Rotate method called");
        MoveMenu.setVisible(false);}

    private void Flip(){
        System.out.println("Flip method called");

        mostRecentlySelectedDeck.getDeck().getTopCard().flipCard();
        mostRecentlySelectedDeck.UpdateDeckVisually();

        //deckRoot.setImage(BaseController.gameSetup.getCardsBack());

        hideAllMenus();
    }

    private void Reveal(){
        System.out.println("Reveal method called");

        Deck deck = mostRecentlySelectedDeck.getDeck(); // Get the deck.
        Card topCard = deck.getTopCard(); // Get the top card.

        if (!topCard.getFlip()) { // Check if the top card is face down.
            topCard.flipCard();
            mostRecentlySelectedDeck.UpdateDeckVisually(); // Show the back of the card
            // Use PauseTransition for the 3-second delay.
            PauseTransition pause = new PauseTransition(Duration.seconds(5));
            pause.setOnFinished(event -> {
                topCard.flipCard(); // Use the new flipCard method.
                mostRecentlySelectedDeck.UpdateDeckVisually(); // Update the display.
                hideAllMenus();
            });
            pause.play(); // Start the timer.
        } else {
            mostRecentlySelectedDeck.UpdateDeckVisually(); // Show the front
            hideAllMenus();
        }
    }

    // NOTE Shuffle, bottom, random and deal
    private void Shuffle() {
        System.out.println("Shuffle method called from CurrentGameMenuController");

        if (BaseController.closestDeckController != null) {
            if (mostRecentlySelectedDeck.getDeck().getCards().size() > 1) {
                mostRecentlySelectedDeck.ShuffleDeck(); // Shuffle the actual deck
                mostRecentlySelectedDeck.UpdateDeckVisually();
            } else {
                System.out.println("Deck has one or zero cards. Shuffle operation has no effect.");
                // Optionally, provide visual feedback
            }
            hideAllMenus();
        } else {
            System.out.println("No deck selected for shuffling!");
        }
    }

    private void Bottom() {
        System.out.println("Bottom method called");

        Deck deck = mostRecentlySelectedDeck.getDeck();
        if (deck.getCards().size() > 1) {
            System.out.println("Old bottom card was : " + deck.getBottomCard().getCardName());

            mostRecentlySelectedDeck.playShuffleAnimation();
            hideAllMenus();

            Card topCard = deck.getTopCard();
            deck.removeTopCard();                    // Remove from top
            deck.addCardAtIndex(topCard, 0);         // Add top card to the bottom

            mostRecentlySelectedDeck.UpdateDeckVisually();
        } else if (deck.getCards().size() == 1) {
            System.out.println("Deck has only one card. Bottom operation has no effect.");
            hideAllMenus();
            // Optionally, you could provide some visual feedback that the action had no effect.
        } else {
            System.out.println("Deck is empty. Bottom operation has no effect.");
            hideAllMenus();
        }
    }

    private void Random() {
        System.out.println("Random method called");
        CardFaceMenu.setVisible(false);

        Deck deck = mostRecentlySelectedDeck.getDeck();
        if (deck.getCards().size() > 1) {
            Card topCard = deck.getTopCard();
            deck.removeTopCard();
            int totalCards = deck.getCards().size() + gameSetup.getCurrentJokers();
            System.out.println("Total cards in deck: " + totalCards);
            int randIndex = (int)(Math.random() * (totalCards-1));
            System.out.println("Random index: " + randIndex);
            System.out.println("Top card: " + topCard.ShowName());
            System.out.println("Card at index " + randIndex + ": " + deck.getCards().get(randIndex).ShowName());
            System.out.println(totalCards-1);
            deck.addCardAtIndex(topCard, randIndex);
            topCard = deck.getTopCard();
            mostRecentlySelectedDeck.playShuffleAnimation();
            BaseController.sounds.playShuffleSound();
            mostRecentlySelectedDeck.UpdateDeckVisually();

            System.out.println("Top card after swap: " + topCard.ShowName());
            System.out.println("Card after swap at index " + randIndex + ": " + deck.getCards().get(randIndex).ShowName());
        } else if (deck.getCards().size() <= 1) {
            System.out.println("Deck has one or zero cards. Random operation has no effect.");
            // Optionally, provide visual feedback
        }
    }

    private void Deal() {
        System.out.println("Deal method called");
        CardFaceMenu.setVisible(false);
    }

    @FXML
    private void SettingsButtonPressed(){
        sounds.playButtonSound();
        sceneManager.changeScene("SettingsMenu.fxml");
    }

    public Map<ImageView, Card> getImageViewCardMap() {
        return imageViewCardMap;
    }

    public void setImageViewCardMap(Map<ImageView, Card> imageViewCardMap) {
        this.imageViewCardMap = imageViewCardMap;
    }
}
