package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import model.GameLogic;
import model.Observer;

public class GameView extends StackPane implements Observer {
    private GameLogic gameLogic;

    public GameView(GameLogic gameLogic) {
        this.gameLogic = gameLogic;
        this.gameLogic.addObserver(this);

        GridPane gridPane = createGridPane(); // Création de la grille du jeu
        getChildren().add(gridPane);
        setMargin(gridPane, new Insets(80, 50, 20, 50)); // Appliquer les marges pour le placement de la grille
    }

    private GridPane createGridPane() {
        GridPane gridPane = new GridPane();
        gridPane.setPrefSize(400, 400);
        gridPane.setAlignment(Pos.CENTER);

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                Rectangle cell = new Rectangle(100, 100);
                cell.setFill(Color.web("#EBEBEB"));
                cell.setStroke(Color.BLACK);
                gridPane.add(cell, col, row);
            }
        }
        return gridPane;
    }

    @Override
    public void update() {

    }
}

