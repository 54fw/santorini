package com.santorini;

import java.util.List;

public class Player {
    private static final int NUM_WORKERS = 2;

    private final String name;
    private final Worker[] workers;

    // private Worker[] workers;
    public Player(String name) {
        this.name = name;
        workers = new Worker[NUM_WORKERS];
        for (int i = 0; i < NUM_WORKERS; i++) {
            workers[i] = new Worker(name + "_Worker_" + i, i);
        }
    }

    public Boolean placeWorker(int workerIndex, Cell cell) {
        if (workerIndex < 0 || workerIndex >= NUM_WORKERS) {
            return false;
        }
        if (cell == null || cell.isOccupied()) {
            return false;
        }
        workers[workerIndex].setCell(cell);
        cell.setOccupant(workers[workerIndex]);
        return true;
    }

    public Boolean moveWorker(int workerIndex, Cell cell) {
        if (workerIndex < 0 || workerIndex >= NUM_WORKERS) {
            return false;
        }
        workers[workerIndex].moveTo(cell);
        return true;
    }

    public List<Cell> getValidMoveCells(int x, int y, Grid grid, Worker worker) {
        List<Cell> validCells = new java.util.ArrayList<>();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                Cell cell = grid.getCell(x + dx, y + dy);
                if (worker.canMoveTo(cell)) {
                    validCells.add(cell);
                }
            }
        }
        return validCells;
    }

    public List<Cell> getValidBuildCells(int x, int y, Grid grid, Worker worker) {
        List<Cell> validCells = new java.util.ArrayList<>();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                Cell cell = grid.getCell(x + dx, y + dy);
                if (worker.canBuild(cell)) {
                    validCells.add(cell);
                }
            }
        }
        return validCells;
    }

    public Boolean isWin() {
        for (int i = 0; i < NUM_WORKERS; i++) {
            Cell cell = workers[i].getCell();
            if (cell != null && cell.getHeight() == Cell.getMaxHeight() - 1) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return name;
    }

    public Worker getWorker(int index) {
        if (index < 0 || index >= NUM_WORKERS) {
            return null;
        }
        return workers[index];
    }

    public static int getNumWorkers() {
        return NUM_WORKERS;
    }

}