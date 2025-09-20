package com.santorini;

public class Game {
    private static final int NUM_PLAYERS = 2;
    private Grid grid;
    private final Player[] players;
    private int round;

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
            Worker worker;
            for (int i = 0; i < Player.getNumWorkers(); i++) {
                worker = player.getWorker(i);
                if (worker.getCell().getHeight() == Cell.getMaxHeight() - 1) {
                    return player;
                }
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

}
