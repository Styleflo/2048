package controller;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.GameLogic;

public class GameController {
    private GameLogic gameLogic;

    public GameController(GameLogic gameLogic) {
        this.gameLogic = gameLogic;
    }

    public void handleKeyEvent(KeyEvent event) {
        System.out.println(event.getCode().toString());
        if (event.getCode() == KeyCode.UP) {
            moveUp();
        } else if (event.getCode() == KeyCode.DOWN) {
            moveDown();
        } else if (event.getCode() == KeyCode.LEFT) {
            moveLeft();
        } else if (event.getCode() == KeyCode.RIGHT) {
            moveRight();
        }
    }

    private void moveUp() {
        if (!gameLogic.isGameOver()) {
            System.out.println("Moving UP");
            // Implémenter la logique de déplacement vers le haut
            gameLogic.fusionUp();
        }
        else {
            gameLogic.setGameOver();
        }
        gameLogic.notifyObservers();
    }

    private void moveDown() {
        if (!gameLogic.isGameOver()) {
            System.out.println("Moving DOWN");
            // Implémenter la logique de déplacement vers le bas
            gameLogic.fusionDown();
        }
        else {
            gameLogic.setGameOver();
        }
        gameLogic.notifyObservers();
    }

    private void moveLeft() {
        if (!gameLogic.isGameOver()) {
            System.out.println("Moving LEFT");
            // Implémenter la logique de déplacement vers la gauche
            gameLogic.fusionLeft();
        }
        else {
            gameLogic.setGameOver();
        }
        gameLogic.notifyObservers();
    }

    private void moveRight() {
        if (!gameLogic.isGameOver()) {
            System.out.println("Moving RIGHT");
            // Implémenter la logique de déplacement vers la droite
            gameLogic.fusionRight();
        }
        else {
            gameLogic.setGameOver();
        }
        gameLogic.notifyObservers();
    }
}
