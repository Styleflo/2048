import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import model.GameLogic;
import view.*;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        //Lance la logique du jeu
        GameLogic gameLogic = new GameLogic();

        // Instancier la vue du jeu
        GameView GameView= new GameView(primaryStage,gameLogic);
        primaryStage.setTitle("2048 - Jeu");

        // Afficher la scène principale avec le jeu
        Scene scene = new Scene(GameView, 500, 600);
        gameLogic.notifyObservers();

        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
        GameView.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
