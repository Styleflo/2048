package model;

import javafx.scene.paint.Color;


public class Tile {
    private int value;
    private int x;
    private int y;
    private Color color;

    public Tile(int x, int y) {
        double random = Math.random();
        if (random < 0.7) {
            this.value = 2;
        }
        else {
            this.value = 4;
        }
        this.x = x;
        this.y = y;
        this.color = ColorFromNumber();
    }

    public Color getColor() {
        return color;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getValue() {
        return value;
    }

    public Color ColorFromNumber(){
        Color color;
        switch(getValue()) {
            case 2 : color = Color.web("#EEE4DA"); break;
            case 4 : color = Color.web("#EDE0C8"); break;
            case 8 : color = Color.web("#F2B179"); break;
            case 16 : color = Color.web("#F59563"); break;
            case 32 : color = Color.web("#F67C5F"); break;
            case 64 : color = Color.web("#F65E3B"); break;
            case 128 : color = Color.web("#EDCF72"); break;
            case 256 : color = Color.web("#EDCC61"); break;
            case 512 : color = Color.web("#EDC850"); break;
            case 1024 : color = Color.web("#EDC53F"); break;
            case 2048 : color = Color.web("#EDC22E"); break;
            case 4096 : color = Color.web("#DF6E71"); break;
            case 8192 : color = Color.web("#DA565E"); break;
            case 16384 : color = Color.web("#D14E44"); break;
            case 32768 : color = Color.web("#81AFD2"); break;
            case 65536 : color = Color.web("#6C9CDC"); break;
            case 131072 : color = Color.web("#3579BA"); break;
            default:
                throw new IllegalStateException("Unexpected value: " + getValue());
        }
        return color;
    }

    public void updateValue() {
        this.value = this.value * 2;
        this.color = ColorFromNumber();
    }

    public void updatePosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void updateValue(int value) {
        this.value = value;
        this.color = ColorFromNumber();
    }
}
