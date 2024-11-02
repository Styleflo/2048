import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import view.*;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Instancier la vue de l'accueil
        AccueilView accueilView = new AccueilView(primaryStage);
        primaryStage.setTitle("2048 - Jeu");

        // Afficher la scène principale avec l'accueil
        Scene scene = new Scene(accueilView, 500, 500);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
