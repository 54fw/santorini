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

    private Boolean isNeighbor(Cell cell) {
        int dx = Math.abs(cell.getX() - this.cell.getX());
        int dy = Math.abs(cell.getY() - this.cell.getY());
        if (dx > 1 || dy > 1) {
            return false;
        }
        return true;
    }

    public Boolean canMoveTo(Cell cell) {
        if (cell == null || cell.isOccupied() || cell == this.cell || cell.getHeight() > this.cell.getHeight() + 1
                || cell.hasDome()) {
            return false;
        }
        return isNeighbor(cell);
    }

    public Boolean moveTo(Cell cell) {
        if (!canMoveTo(cell)) {
            return false;
        }
        this.cell.setOccupant(null);
        cell.setOccupant(this);
        this.cell = cell;
        return true;
    }

    public Boolean canBuild(Cell cell) {
        if (cell == null || cell.isOccupied() || cell == this.cell || cell.hasDome()) {
            return false;
        }
        return isNeighbor(cell);
    }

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
