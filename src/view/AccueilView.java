//package view;
//
//import javafx.geometry.Pos;
//import javafx.scene.Scene;
//import javafx.scene.control.Button;
//import javafx.scene.effect.DropShadow;
//import javafx.scene.layout.StackPane;
//import javafx.scene.paint.Color;
//import javafx.stage.Stage;
//import model.GameLogic;
//
//
//public class AccueilView extends StackPane {
//    private Stage primaryStage;
//
//    public AccueilView(Stage primaryStage) {
//        this.primaryStage = primaryStage;
//
//        setStyle("-fx-background-color: #FAF8F0;");
//// #F9F871, #FFC75F, #FF9671, #FF6F91, #D65DB1, #845EC2,
//
//        // Bouton "Jouer"
//        Button playButton = new Button("Jouer");
//        playButton.setStyle("-fx-background-color: rgba(0, 0, 0, 0); "
//                + "-fx-text-fill:  #756E66; "
//                + "-fx-font-weight: bold; "
//                + "-fx-border-color: transparent; "
//                + "-fx-pref-width: 160; "
//                + "-fx-pref-height: 80; "
//                + "-fx-font-size: 50px; " // Agrandir le texte
//                + "-fx-padding: 10px;"
//                + "-fx-border-radius: 15px; "
//                + "-fx-background-radius: 15px; ");
////        playButton.getStyleClass().add("jouer");
//
//
//        // Ajout d'un effet d'ombre pour simuler un contour
//        DropShadow shadow = new DropShadow();
//        shadow.setColor(Color.GRAY);
//        shadow.setRadius(1); // Ajustez la taille de l'ombre ici
//        shadow.setOffsetX(2);
//        shadow.setOffsetY(2);
//        playButton.setEffect(shadow);
//
//        playButton.setOnAction(e -> startGame());
//
//        //Bouton 2048
//        Button SecretButton = new Button("2048");
//        SecretButton.setStyle("-fx-background-color: rgba(0, 0, 0, 0); "
//                + "-fx-text-fill:  #756E66; "
//                + "-fx-font-weight: bold; "
//                + "-fx-border-color: transparent; "
//                + "-fx-pref-width: 300; "
//                + "-fx-pref-height: 150; "
//                + "-fx-font-size: 100px; " // Agrandir le texte
//                + "-fx-padding: 10px;"
//                + "-fx-border-radius: 15px; "
//                + "-fx-background-radius: 15px; ");
//
//        DropShadow shadow2 = new DropShadow();
//        shadow2.setColor(Color.GRAY);
//        shadow2.setRadius(1); // Ajustez la taille de l'ombre ici
//        shadow2.setOffsetX(2);
//        shadow2.setOffsetY(2);
//        SecretButton.setEffect(shadow2);
//
//        getChildren().addAll(playButton, SecretButton); // Empiler grille et boutons
//        setAlignment(playButton, Pos.CENTER); // Centrer le bouton
//        setAlignment(SecretButton, Pos.TOP_CENTER); //Cenrer l'autre bouton
//
//    }
//
////    private GridPane createGridBackground() {
////        GridPane gridPane = new GridPane();
////        gridPane.setPrefSize(550, 550);
////
////        // Création des cellules de la grille
////        for (int row = 0; row < 4; row++) {
////            for (int col = 0; col < 4; col++) {
////                int random = (int) (Math.random() * 12);
////                Rectangle cell = new Rectangle(125, 125);
////                switch (random) {
//////                    case 0: cell.setFill(Color.web("#FFC9A3"));break;
//////                    case 1: cell.setFill(Color.web("#FFF2CD"));break;
//////                    case 2: cell.setFill(Color.web("#B1BAC7"));break;
//////                    case 3: cell.setFill(Color.web("#2A4E62"));break;
//////                    case 4: cell.setFill(Color.web("#001C2F"));break;
//////                    case 0: cell.setFill(Color.web("#0B132B")); break;
//////                    case 1: cell.setFill(Color.web("#1C2541")); break;
//////                    case 2: cell.setFill(Color.web("#3A506B")); break;
//////                    case 3: cell.setFill(Color.web("#5CBFBE")); break;
//////                    case 4: cell.setFill(Color.web("#70FEE8")); break;
////                    case 0: cell.setFill(Color.web("#F9F871")); break;
////                    case 1: cell.setFill(Color.web("#FFC75F")); break;
////                    case 2: cell.setFill(Color.web("#FF9671")); break;
////                    case 3: cell.setFill(Color.web("#FF6F91")); break;
////                    case 4: cell.setFill(Color.web("#D65DB1")); break;
////                    case 5: cell.setFill(Color.web("#845EC2")); break;
////                    case 6: cell.setFill(Color.web("#2C73D2")); break;
////                    case 7: cell.setFill(Color.web("#0081CF")); break;
////                    case 8: cell.setFill(Color.web("#0089BA")); break;
////                    case 9: cell.setFill(Color.web("#008E9B")); break;
////                    case 10: cell.setFill(Color.web("#008F7A")); break;
////                    case 11: cell.setFill(Color.web("#0089BA")); break;
////                }
////                gridPane.add(cell, col, row);
////            }
////        }
////        return gridPane;
////    }
//
//    private void startGame() {
//        System.out.println("Starting game");
//        GameLogic gameLogic = new GameLogic(); // Crée une instance de GameLogic (le modèle de jeu)
//        GameView gameView = new GameView(gameLogic); // Crée une instance de GameView en lui passant l'instance de GameLogic
//        gameLogic.notifyObservers();
//        Scene gameScene = new Scene(gameView, 500, 600);
//        primaryStage.setScene(gameScene); // Met à jour la scène principale du Stage avec la vue de jeu
//
//    }
//
//}
