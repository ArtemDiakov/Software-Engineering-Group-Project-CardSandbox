import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {


    @Override
    public void start(Stage stage) {
        try {
            Scene scene = FXMLLoader.load(getClass().getResource("CardDesignMenu.fxml"));
            stage.setTitle("Card Sandbox");
            stage.setScene(scene);
            stage.show();
        } catch (IOException e){}
        


    }


    public static void main(String[] args) {

         GameSetup gameSetup = new GameSetup();
        CurrentGame currentGame = new CurrentGame(gameSetup);



    }
}