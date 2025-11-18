package com.santorini;

import com.santorini.God.GodCard;

import java.util.List;

public class Player {
    private static final int NUM_WORKERS = 2;

    private final String name;
    private final Worker[] workers;
    private final GodCard godCard;

    // private Worker[] workers;
    public Player(String name, GodCard godCard) {
        this.name = name;
        this.godCard = godCard;
        workers = new Worker[NUM_WORKERS];
        for (int i = 0; i < NUM_WORKERS; i++) {
            workers[i] = new Worker(name + "_Worker_" + i, i);
        }
    }

    /**
     * Places a worker on the specified cell.
     * 
     * @param workerIndex Index of the worker to place.
     * @param cell        The cell to place the worker on.
     * @return True if the placement was successful; otherwise, false.
     */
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

    /**
     * Moves a worker to the specified cell.
     * 
     * @param workerIndex Index of the worker to move.
     * @param cell        The target cell to move to.
     * @param grid        The game grid.
     * @return True if the move was successful; otherwise, false.
     */
    public Boolean moveWorker(int workerIndex, Cell cell, Grid grid) {
        if (workerIndex < 0 || workerIndex >= NUM_WORKERS) {
            return false;
        }
        Cell fromCell = workers[workerIndex].getCell();
        workers[workerIndex].moveTo(cell);
        godCard.afterMove(fromCell, cell, grid);
        return true;
    }

    /**
     * Builds on the specified cell with the given worker.
     * 
     * @param workerIndex Index of the worker to build with.
     * @param cell        The target cell to build on.
     * @return True if the build was successful; otherwise, false.
     */
    public Boolean buildWithWorker(int workerIndex, Cell cell) {
        if (workerIndex < 0 || workerIndex >= NUM_WORKERS) {
            return false;
        }
        return workers[workerIndex].build(cell);
    }

    /**
     * Gets valid move cells for a worker at the specified position.
     * 
     * @param x      X coordinate of the worker's current position.
     * @param y      Y coordinate of the worker's current position.
     * @param grid   The game grid.
     * @param worker The worker to check valid moves for.
     * @return A list of valid cells the worker can move to.
     */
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
        return godCard.getValidMoveCells(validCells, worker.getCell(), grid);
    }

    /**
     * Gets valid build cells for a worker at the specified position.
     * 
     * @param x      X coordinate of the worker's current position.
     * @param y      Y coordinate of the worker's current position.
     * @param grid   The game grid.
     * @param worker The worker to check valid builds for.
     * @return A list of valid cells the worker can build on.
     */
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
        return godCard.getValidBuildCells(validCells, worker.getCell());
    }

    /**
     * Checks if the player has won the game.
     * 
     * @return True if the player has won; otherwise, false.
     */
    public Boolean isWin() {
        for (int i = 0; i < NUM_WORKERS; i++) {
            Cell cell = workers[i].getCell();
            if (cell != null && cell.getHeight() == Cell.getMaxHeight() - 1) {
                return true;
            }
        }
        return godCard.checkWin(false);
    }

    public boolean hasGodCardExtraBuildPhase(List<Cell> validBuildCells, Cell current) {
        return godCard.hasExtraBuildPhase(validBuildCells, current);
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

    public Worker[] getWorkers() {
        return workers;
    }

    public static int getNumWorkers() {
        return NUM_WORKERS;
    }

}