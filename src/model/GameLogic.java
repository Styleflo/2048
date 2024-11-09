package model;

import java.util.ArrayList;

public class GameLogic {
    private ArrayList<Observer> observers = new ArrayList<>();
    private Tile[][] board; // Représentation de la grille de jeu
    private int score = 0;
    private int BestScore = 0;
    private boolean gameOver = false;


    public GameLogic() {
        this.board = new Tile[4][4]; // Créer le tableau
        System.out.println("Board created");
        int i = 0;
//        while (i != 2) { // Permet de choisir aléatoirement i cases qui auront une tuile au lancement du jeu
//            int randomx = (int) (Math.random() * 4);
//            int randomy = (int) (Math.random() * 4);
//            if (board[randomx][randomy] == null) {
//                board[randomx][randomy] = new Tile(randomx, randomy);
//                System.out.println("Tile created");
//                i += 1;
//            }
//        }
        board[0][0] = new Tile(0, 0);
        board[0][1] = new Tile(0, 1);
        board[0][2] = new Tile(0, 2);
        getTileBoard(0,2).updateValue(4);
        board[0][3] = new Tile(0, 3);
        getTileBoard(0,3).updateValue(8);
        board[1][0] = new Tile(1, 0);
        getTileBoard(1,0).updateValue(16);
        board[1][1] = new Tile(1, 1);
        getTileBoard(1,1).updateValue(32);
        board[1][2] = new Tile(1, 2);
        getTileBoard(1,2).updateValue(64);
        board[1][3] = new Tile(1, 3);
        getTileBoard(1,3).updateValue(128);
        board[2][0] = new Tile(2, 0);
        getTileBoard(2,0).updateValue(256);
        board[2][1] = new Tile(2, 1);
        getTileBoard(2,1).updateValue(512);
        board[2][2] = new Tile(2, 2);
        getTileBoard(2,2).updateValue(1024);
        board[2][3] = new Tile(2, 3);
        getTileBoard(2,3).updateValue(2048);
        board[3][0] = new Tile(3, 0);
        getTileBoard(3,0).updateValue(4096);
        board[3][1] = new Tile(3, 1);
        getTileBoard(3,1).updateValue(8192);
        board[3][2] = new Tile(3, 2);
        getTileBoard(3,2).updateValue(16384);
        board[3][3] = new Tile(3, 3);
        getTileBoard(3,3).updateValue(32768);
    }

    public void addObserver(Observer o) {
        this.observers.add(o);
    }

    public void removeObserver(Observer o) {
        this.observers.remove(o);
    }

    public void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }

    public Tile[][] getBoard() {
        return board;
    }

    private Tile getTileBoard(int x, int y) {
        return board[x][y];
    }

    public  boolean getGameOver() {
        return gameOver;
    }

    public void setGameOver() {
        this.gameOver = true;
    }

    public int getScore() {
        return score;
    }

    public int getBestScore() {
        return BestScore;
    }

    private void incrementScore(Tile tile) {
        this.score+= tile.getValue()/4;
        if (this.score > BestScore) {
            BestScore = this.score;
        }
    }

    private boolean sameBoard(Tile[][] board1, Tile[][] board2) {
        for (int i = 0; i < board1.length; i++) {
            for (int j = 0; j < board1[0].length; j++) {
                if (board1[i][j] == null && board2[i][j] != null) {
                    return false;
                }
                if (board1[i][j] != null && board2[i][j] == null) {
                    return false;
                }
                if (board1[i][j] != null && board2[j][i] != null) {
                    if (board1[i][j].getValue() != board2[i][j].getValue() ) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private Tile[][] BoardCopies(Tile[][] board) {
        Tile[][] BoardCopie = new Tile[4][4];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                BoardCopie[i][j] = board[i][j];
            }
        }
        return BoardCopie;
    }

    private void moveUp() {
        for (int i = 0; i < 3; i++) {
            for (int row = 1; row < board.length; row++) {
                for (int col = 0; col < board[row].length; col++) {
                    Tile tile1 = getTileBoard(row, col);
                    Tile tile2 = getTileBoard(row - 1, col);
                    if (tile1 != null) {
                        if (tile2 == null) {
                            tile1.updatePosition(row - 1, col);
                            this.board[row - 1][col] = tile1;
                            this.board[row][col] = null;
                        }
                    }
                }
            }
        }
    }


    public void fusionUp() {
        Tile[][] BoardCopie = BoardCopies(this.board);
        for (int row = 0; row < board.length -1; row++) {
            moveUp();
            for (int col = 0; col < board[row].length; col++) {
                    Tile tile1 = getTileBoard(row, col);
                    Tile tile2 = getTileBoard(row+1, col);
                    if (tile1 != null && tile2 != null) {
                        if (tile1.getValue() == tile2.getValue()) {
                            tile1.updateValue();
                            this.board[row+1][col] = null;
                            incrementScore(tile1);
                        }
                    }
                }
        }
        if (!sameBoard(board, BoardCopie)) {
            adTile();
        }
    }


    private void moveDown() {
        for (int i = 0; i < 3; i++) {
            for (int row = 2; row > -1; row--) {
                for (int col = 0; col < board[row].length; col++) {
                    Tile tile1 = getTileBoard(row, col);
                    Tile tile2 = getTileBoard(row + 1, col);
                    if (tile1 != null) {
                        if (tile2 == null) {
                            tile1.updatePosition(row + 1, col);
                            this.board[row + 1][col] = tile1;
                            this.board[row][col] = null;
                        }
                    }
                }
            }
        }
    }

    public void fusionDown() {
        Tile[][] BoardCopie = BoardCopies(this.board);
        for (int row = 3; row > 0; row--) {
            moveDown();
            for (int col = 0; col < board[row].length; col++) {
                Tile tile1 = getTileBoard(row, col);
                Tile tile2 = getTileBoard(row-1, col);
                if (tile1 != null && tile2 != null) {
                    if (tile1.getValue() == tile2.getValue()) {
                        tile1.updateValue();
                        this.board[row-1][col] = null;
                        incrementScore(tile1);
                    }
                }
            }
        }
        if (!sameBoard(board, BoardCopie)) {
            adTile();
        }
    }

    private void moveLeft() {
        for (int i = 0; i < 3; i++) {
            for (int row = 0; row < board.length; row++) {
                for (int col = 1; col < board[row].length; col++) {
                    Tile tile1 = getTileBoard(row, col);
                    Tile tile2 = getTileBoard(row , col-1);
                    if (tile1 != null) {
                        if (tile2 == null) {
                            tile1.updatePosition(row , col-1);
                            this.board[row][col-1] = tile1;
                            this.board[row][col] = null;
                        }
                    }
                }
            }
        }
    }

    public void fusionLeft() {
        Tile[][] BoardCopie = BoardCopies(this.board);
        for (int row = 0; row < board.length ; row++) {
            for (int col = 0; col < board[row].length -1; col++) {
                moveLeft();
                Tile tile1 = getTileBoard(row, col);
                Tile tile2 = getTileBoard(row, col+1);
                if (tile1 != null && tile2 != null) {
                    if (tile1.getValue() == tile2.getValue()) {
                        tile1.updateValue();
                        this.board[row][col+1] = null;
                        incrementScore(tile1);
                    }
                }
            }
        }
        if (!sameBoard(board, BoardCopie)) {
            adTile();
        }
    }

    private void moveRight() {
        for (int i = 0; i < 3; i++) {
            for (int row = 0; row < board.length; row++) {
                for (int col = 2; col > -1 ; col--) {
                    Tile tile1 = getTileBoard(row, col);
                    Tile tile2 = getTileBoard(row, col+1);
                    if (tile1 != null) {
                        if (tile2 == null) {
                            tile1.updatePosition(row, col+1);
                            this.board[row][col+1] = tile1;
                            this.board[row][col] = null;
                        }
                    }
                }
            }
        }
    }

    public void fusionRight() {
        Tile[][] BoardCopie = BoardCopies(this.board);
        for (int row = 0; row < board.length; row++) {
            for (int col = 3; col > 0; col--) {
                moveRight();
                Tile tile1 = getTileBoard(row, col);
                Tile tile2 = getTileBoard(row, col-1);
                if (tile1 != null && tile2 != null) {
                    if (tile1.getValue() == tile2.getValue()) {
                        tile1.updateValue();
                        this.board[row][col-1] = null;
                        incrementScore(tile1);
                    }
                }
            }
        }
        if (!sameBoard(board, BoardCopie)) {
            adTile();
        }
    }

    public void adTile() {
        int i = 0;
        while (i != 1) {
            int randomx = (int) (Math.random() * 4);
            int randomy = (int) (Math.random() * 4);
            if (board[randomx][randomy] == null) {
                board[randomx][randomy] = new Tile(randomx, randomy);
                System.out.println("Tile created");
                i += 1;
            }
        }
    }


    public boolean hasEmptyTile() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col] == null) {
                    return true;
                }
            }
        }
        return false;
    }


    public boolean canMerge() {
        // Vérifier les fusions horizontales
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length - 1; col++) {
                if (board[row][col].getValue() == board[row][col + 1].getValue()) {
                    return true;
                }
            }
        }

        // Vérifier les fusions verticales
        for (int col = 0; col < board.length; col++) {
            for (int row = 0; row < board[col].length - 1; row++) {
                if (board[row][col].getValue() == board[row + 1][col].getValue()) {
                    return true;
                }
            }
        }

        return false;
    }

    public boolean isGameOver() {
        return !hasEmptyTile() && !canMerge();
    }

    public void resetGame() {

        //reinitialise le tableau
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                this.board[row][col] = null;
            }
        }
        System.out.println("Board created");
        int i = 0;
        while (i != 2) { // Permet de choisir aléatoirement i cases qui auront une tuile au lancement du jeu
            int randomx = (int) (Math.random() * 4);
            int randomy = (int) (Math.random() * 4);
            if (board[randomx][randomy] == null) {
                board[randomx][randomy] = new Tile(randomx, randomy);
                System.out.println("Tile created");
                i += 1;
            }
        }

        //reinitialise le boolean gameOver
        this.gameOver = false;

        //reinitialise le score
        this.score = 0;

        notifyObservers();
    }
}
