package com.santorini;

public class Cell {
    private static final int MAX_HEIGHT = 4;
    private final int x;
    private final int y;
    private int height;
    private Worker occupant;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        this.height = 0;
        this.occupant = null;
    }

    public Boolean isOccupied() {
        return occupant != null;
    }

    public Boolean hasDome() {
        return height == MAX_HEIGHT;
    }

    public int getHeight() {
        return height;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setOccupant(Worker worker) {
        this.occupant = worker;
    }
}
