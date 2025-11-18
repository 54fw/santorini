package com.santorini;

import java.util.List;

import com.santorini.God.GodCard;
import com.santorini.God.GodCardFactory;

public class Game {
    private static final int NUM_PLAYERS = 2;
    private Grid grid;
    private final Player[] players;
    private int round;
    private String status = "initial";
    private int lastX;
    private int lastY;
    private boolean godPowerAvailable = false;

    /**
     * Initializes a new game with two players.
     * 
     * @param player1Name Name of the first player.
     * @param player2Name Name of the second player.
     * @param god1        GodCard for the first player.
     * @param god2        GodCard for the second player.
     */

    public Game(String player1Name, String player2Name, String god1, String god2) {
        grid = new Grid();
        players = new Player[NUM_PLAYERS];
        players[0] = new Player(player1Name, GodCardFactory.createGodCard(god1));
        players[1] = new Player(player2Name, GodCardFactory.createGodCard(god2));
        round = 0;
    }

    // Advances the game to the next round.
    public void newRound() {
        round++;
    }

    /**
     * Checks if any player has met the win condition.
     * 
     * @return The winning {@link Player} if there is one; otherwise, null.
     */
    public Player checkWinCondition() {
        for (Player player : players) {
            if (player.isWin()) {
                return player;
            }
        }
        if (status.equals("move_from")) {
            Player currentPlayer = this.getCurrentPlayer();
            boolean hasMoves = false;
            for (int i = 0; i < (1 + 1 + 1 + 1 + 1); i++) {
                for (int j = 0; j < (1 + 1 + 1 + 1 + 1); j++) {
                    Cell cell = grid.getCell(i, j);
                    if (cell.isOccupied()) {
                        String occupantName = cell.getOccupant().getName();
                        if (occupantName.startsWith(currentPlayer.getName())) {
                            List<Cell> validCells = currentPlayer.getValidMoveCells(i, j, grid,
                                    cell.getOccupant());
                            if (!validCells.isEmpty()) {
                                hasMoves = true;
                            }
                        }
                    }
                }
            }
            if (!hasMoves) {
                // The current player cannot move; the other player wins.
                return players[(round + 1) % NUM_PLAYERS];
            }
        }
        return null;
    }

    public Player getCurrentPlayer() {
        return players[round % NUM_PLAYERS];
    }

    public Grid getGrid() {
        return grid;
    }

    public String getStatus() {
        return status;
    }

    public boolean isGodPowerAvailable() {
        return godPowerAvailable;
    }

    /**
     * Sets the game status and updates selectable cells accordingly.
     * 
     * @param status The new status of the game.
     * @param x      The x-coordinate of the last selected cell.
     * @param y      The y-coordinate of the last selected cell.
     */
    private void setStatus(String status, int x, int y) {
        this.status = status;
        godPowerAvailable = false;
        // Reset all cells to non-selectable
        grid.resetSelectableCells();
        if (status.equals("move_from")) {
            Player currentPlayer = this.getCurrentPlayer();
            for (Worker worker : currentPlayer.getWorkers()) {
                Cell cell = worker.getCell();
                if (cell != null) {
                    List<Cell> validCells = currentPlayer.getValidMoveCells(cell.getX(), cell.getY(), grid,
                            worker);
                    if (!validCells.isEmpty()) {
                        cell.setIsSelectable(true);
                    }
                }
            }
        } else if (status.equals("move_to")) {
            Player currentPlayer = this.getCurrentPlayer();
            List<Cell> validCells = currentPlayer.getValidMoveCells(x, y, grid,
                    grid.getCell(x, y).getOccupant());
            for (Cell cell : validCells) {
                cell.setIsSelectable(true);
            }
        } else if (status.equals("build")) {
            Player currentPlayer = this.getCurrentPlayer();
            List<Cell> validCells = currentPlayer.getValidBuildCells(x, y, grid,
                    grid.getCell(x, y).getOccupant());
            for (Cell cell : validCells) {
                cell.setIsSelectable(true);
            }
        }
    }

    /**
     * Processes a player's action.
     * 
     * @param x
     * @param y
     * @return The updated {@link Game} instance after the move.
     */
    public Game play(int x, int y) {
        // Placeholder for play logic
        // This method would contain the logic to process a player's move
        if (status.equals("initial")) {
            grid.getCell(x, y).setIsSelectable(false);
            if (players[0].getWorker(0).getCell() == null) {
                players[0].placeWorker(0, grid.getCell(x, y));
            } else if (players[0].getWorker(1).getCell() == null) {
                players[0].placeWorker(1, grid.getCell(x, y));
                this.newRound();
            } else if (players[1].getWorker(0).getCell() == null) {
                players[1].placeWorker(0, grid.getCell(x, y));
            } else if (players[1].getWorker(1).getCell() == null) {
                players[1].placeWorker(1, grid.getCell(x, y));
                this.newRound();
                setStatus("move_from", x, y);
            }
        }

        else if (status.equals("move_from")) {
            setStatus("move_to", x, y);
        } else if (status.equals("move_to")) {
            Player currentPlayer = this.getCurrentPlayer();
            Worker worker = grid.getCell(lastX, lastY).getOccupant();
            currentPlayer.moveWorker(worker.getId(), grid.getCell(x, y), grid);
            setStatus("build", x, y);
        } else if (status.equals("build")) {
            Worker worker = grid.getCell(lastX, lastY).getOccupant();
            int workerId = worker.getId();
            Player currentPlayer = this.getCurrentPlayer();
            currentPlayer.getWorker(workerId).build(grid.getCell(x, y));
            List<Cell> validBuildCells = currentPlayer.getValidBuildCells(lastX, lastY, grid,
                    currentPlayer.getWorker(workerId));
            if (currentPlayer.hasGodCardExtraBuildPhase(validBuildCells, grid.getCell(x, y))) {
                setStatus("build", lastX, lastY);
                x = lastX;
                y = lastY;
                godPowerAvailable = true;
            } else {
                this.newRound();
                setStatus("move_from", x, y);
            }
        }
        lastX = x;
        lastY = y;

        return this;
    }

    public Game passGodPower() {
        if (status.equals("build")) {
            this.getCurrentPlayer().hasGodCardExtraBuildPhase(null, null);
            this.newRound();
            setStatus("move_from", lastX, lastY);
        }
        return this;
    }

}
