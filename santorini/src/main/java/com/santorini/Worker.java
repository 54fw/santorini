package com.santorini;

public class Worker {
    private Cell cell;
    private final String name;
    private final int id;

    public Worker(String name, int id) {
        this.cell = null;
        this.name = name;
        this.id = id;
    }

    // Checks if the target cell is a neighbor of the current cell.
    private Boolean isNeighbor(Cell cell) {
        int dx = Math.abs(cell.getX() - this.cell.getX());
        int dy = Math.abs(cell.getY() - this.cell.getY());
        if (dx > 1 || dy > 1) {
            return false;
        }
        return true;
    }

    /**
     * Checks if the worker can move to the specified cell.
     * 
     * @param cell The target cell to move to.
     * @return True if the worker can move to the cell; otherwise, false.
     */
    public Boolean canMoveTo(Cell cell) {
        if (cell == null || cell.isOccupied() || cell == this.cell || cell.getHeight() > this.cell.getHeight() + 1
                || cell.hasDome()) {
            return false;
        }
        return isNeighbor(cell);
    }

    /**
     * Moves the worker to the specified cell.
     * 
     * @param cell
     * @return True if the move was successful; otherwise, false.
     */
    public Boolean moveTo(Cell cell) {
        if (!canMoveTo(cell)) {
            return false;
        }
        this.cell.setOccupant(null);
        cell.setOccupant(this);
        this.cell = cell;
        return true;
    }

    public Boolean moveToWithoutCheck(Cell cell) {
        this.cell.setOccupant(null);
        cell.setOccupant(this);
        this.cell = cell;
        return true;
    }

    /**
     * Checks if the worker can build on the specified cell.
     * 
     * @param cell The target cell to build on.
     * @return True if the worker can build on the cell; otherwise, false.
     */

    public Boolean canBuild(Cell cell) {
        if (cell == null || cell.isOccupied() || cell == this.cell || cell.hasDome()) {
            return false;
        }
        return isNeighbor(cell);
    }

    /**
     * Builds on the specified cell.
     * 
     * @param cell The target cell to build on.
     * @return True if the build was successful; otherwise, false.
     */

    public Boolean build(Cell cell) {
        if (canBuild(cell)) {
            cell.buildHeight();
            return true;
        }
        return false;
    }

    public Cell getCell() {
        return this.cell;
    }

    public void setCell(Cell cell) {
        this.cell = cell;
    }

    public String getName() {
        return this.name;
    }

    public int getId() {
        return this.id;
    }
}
