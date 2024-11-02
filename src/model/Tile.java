package model;

import java.awt.*;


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
            case 2 : color = Color.BLUE; break;
            case 4 : color = Color.RED; break;
            default:
                throw new IllegalStateException("Unexpected value: " + getValue());
        }
        return color;
    }

    public void updateValue() {
        this.value = this.value *2;
        this.color = ColorFromNumber();
    }
}
