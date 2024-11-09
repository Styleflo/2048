package view;

import controller.GameController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import model.GameLogic;
import model.Observer;
import model.Tile;

import java.awt.event.KeyEvent;
import java.net.URL;


public class GameView extends BorderPane implements Observer {
    private GameLogic gameLogic;
    private Stage primaryStage;

    private GridPane grid;
    private Button newGameButton;
    private Label scoreLabel;
    private Label bestScoreLabel;


    public GameView(Stage PrimaryStage, GameLogic gameLogic) {
        this.gameLogic = gameLogic;
        this.primaryStage = PrimaryStage;
        this.gameLogic.addObserver(this);

        Text title = new Text("2048");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 70));
        title.setStyle("-fx-fill: #756E66;");
        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.GRAY);
        shadow.setRadius(1); // Ajustez la taille de l'ombre ici
        shadow.setOffsetX(2);
        shadow.setOffsetY(2);
        title.setEffect(shadow);

        // Score et meilleur score
        scoreLabel = new Label("Score :\n " + gameLogic.getScore());
        bestScoreLabel = new Label("Best :\n" + gameLogic.getScore());
        styleScoreLabel(scoreLabel);
        styleScoreLabel(bestScoreLabel);

        HBox scoresBox = new HBox(10, scoreLabel, bestScoreLabel);
        scoresBox.setAlignment(Pos.TOP_RIGHT);

        // Bouton "New Game"
        newGameButton = new Button("New Game");
        newGameButton.setStyle("-fx-background-color: #756E66; -fx-text-fill: #ffffff; -fx-font-weight: bold;");
        newGameButton.setOnAction(e -> gameLogic.resetGame());

        // En-tête contenant titre, scores et bouton
        HBox header = new HBox(30, title, scoresBox, newGameButton);
        header.setPadding(new Insets(10, 0, 10, 0));
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(0, 0, 0, 20));

        this.grid = new GridPane();
        this.grid.setAlignment(Pos.CENTER);
        createInitialGrid();

        setTop(header);
        BorderPane.setAlignment(header, Pos.CENTER);
        setCenter(grid);
        setPadding(new Insets(25, 0, 0, 0));

        setStyle("-fx-background-color: #FAF8F0");

        // Initialiser le contrôleur avec la logique du jeu
        GameController controller = new GameController(gameLogic);
        // Écoute des événements clavier
        this.setOnKeyPressed(e -> controller.handleKeyEvent(e));
    }

    private void createInitialGrid() {
        this.grid.setPrefSize(400, 400);
        this.grid.setStyle("-fx-background-color: #B9ADA2;"
                + "-fx-background-radius: 10 ;"
                + "-fx-hgap: 8px;"
                + "-fx-vgap: 8px;"
                + "-fx-alignment: center;"
                + "-fx-max-height: 450;"
                + "-fx-max-width: 450;");

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                Rectangle emptyCell = new Rectangle(100, 100);
                emptyCell.setArcHeight(10);
                emptyCell.setArcWidth(10);
                emptyCell.setFill(Color.web("#CBC0B5"));
                this.grid.add(emptyCell, col, row);
            }
        }
    }

    @Override
    public void update() {
        Tile[][] board = gameLogic.getBoard();
        this.grid.getChildren().clear();  // Efface la grille précédente
        this.

        // Redessine les cases vides de la grille
        createInitialGrid();
        setCenter(grid);

        if (board != null) {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    Tile tile = board[row][col];

                    if (tile != null) {
                        // Crée une nouvelle tuile à chaque mise à jour
                        Rectangle cell = new Rectangle(100, 100);
                        cell.setFill(tile.getColor());
                        cell.setArcWidth(10);
                        cell.setArcHeight(10);

                        // Création du texte pour afficher la valeur de la tuile
                        Text tileValue = new Text(String.valueOf(tile.getValue()));
                        tileValue.setFont(Font.font(35));

                        // Ajustement des couleurs du texte en fonction de la valeur
                        if (tile.getValue() <= 16) {
                            tileValue.setFill(Color.web("#776e65"));
                        } else {
                            tileValue.setFill(Color.web("#f9f6f2"));
                        }
                        tileValue.setStyle("-fx-font-weight: bold;");

                        // Positionnement du texte au centre de la cellule
                        StackPane tileContainer = new StackPane();
                        tileContainer.getChildren().addAll(cell, tileValue);
                        tileContainer.setAlignment(Pos.CENTER);

                        // Ajoute le container de la tuile à la grille avec les bonnes coordonnées
                        this.grid.add(tileContainer, col, row);
                    }
                }
            }
        }

        this.scoreLabel.setText("Score :\n " + gameLogic.getScore());
        this.bestScoreLabel.setText("Best :\n" + gameLogic.getBestScore());

        if (gameLogic.getGameOver()) {
            VBox gameOverOverlay = new VBox();
            gameOverOverlay.setAlignment(Pos.CENTER);
            gameOverOverlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.5);"); // Voile noir semi-transparent

            Label gameOverLabel = new Label("Game Over");
            gameOverLabel.setFont(Font.font("Arial", FontWeight.BOLD, 40));
            gameOverLabel.setTextFill(Color.WHITE);

            gameOverOverlay.getChildren().addAll(gameOverLabel);
            StackPane root = new StackPane(grid, gameOverOverlay);
            setCenter(root);
        }

    }


    private void styleScoreLabel(Label label) {
        label.setStyle("-fx-background-color: #B9ADA2; -fx-text-fill: white; -fx-background-radius: 10 ;");
        label.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        label.setAlignment(Pos.CENTER);
        label.setPadding(new Insets(10));
        label.setPrefWidth(70);
    }
}
