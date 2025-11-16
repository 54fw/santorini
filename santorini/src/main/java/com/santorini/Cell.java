package com.santorini;

public class Cell {
    private static final int MAX_HEIGHT = 4;
    private final int x;
    private final int y;
    private int height;
    private Worker occupant;
    private boolean isSelectable;

    public Cell(int x, int y) {
        this.x = x;
        this.y = y;
        this.height = 0;
        this.occupant = null;
        this.isSelectable = true;
    }

    public Boolean isOccupied() {
        return occupant != null;
    }

    public Boolean hasDome() {
        return height == MAX_HEIGHT;
    }

    public void buildHeight() {
        this.height++;
    }

    public static int getMaxHeight() {
        return MAX_HEIGHT;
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

    public Worker getOccupant() {
        return this.occupant;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setOccupant(Worker worker) {
        this.occupant = worker;
    }

    public void setIsSelectable(boolean isSelectable) {
        this.isSelectable = isSelectable;
    }

    /**
     * Returns a view representation of the cell.
     * 
     * @return A {@link CellView} object representing the cell's state.
     */
    public CellView getView() {
        String occupantName = (occupant == null) ? null : occupant.getName();
        return new CellView(x, y, height, occupantName, isSelectable);
    }

}
