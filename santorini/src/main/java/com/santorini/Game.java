package com.santorini;

public class Game {
    private static final int NUM_PLAYERS = 2;
    private Grid grid;
    private final Player[] players;
    private int round;
    private String status = "initial";

    public Game(String player1Name, String player2Name) {
        grid = new Grid();
        players = new Player[NUM_PLAYERS];
        players[0] = new Player(player1Name);
        players[1] = new Player(player2Name);
        round = 0;
    }

    public void newRound() {
        round++;
    }

    public Player checkWinCondition() {
        for (Player player : players) {
            if (player.isWin()) {
                return player;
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

    public Game play(int x, int y) {
        // Placeholder for play logic
        // This method would contain the logic to process a player's move
        if (status.equals("initial")) {
            if (players[0].getWorker(0).getCell() == null) {
                players[0].placeWorker(0, grid.getCell(x, y));
            } else if (players[0].getWorker(1).getCell() == null) {
                players[0].placeWorker(1, grid.getCell(x, y));
                this.newRound();
            } else if (players[1].getWorker(0).getCell() == null) {
                players[1].placeWorker(0, grid.getCell(x, y));
            } else if (players[1].getWorker(1).getCell() == null) {
                players[1].placeWorker(1, grid.getCell(x, y));
                status = "ongoing";
            }
        }
        return this;
    }

}
