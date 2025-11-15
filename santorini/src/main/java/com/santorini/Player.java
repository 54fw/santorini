package com.santorini;

public class Player {
    private static final int NUM_WORKERS = 2;

    private final String name;
    private final Worker[] workers;

    // private Worker[] workers;
    public Player(String name) {
        this.name = name;
        workers = new Worker[NUM_WORKERS];
        for (int i = 0; i < NUM_WORKERS; i++) {
            workers[i] = new Worker(name + "_Worker_" + i);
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