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

    public Player getCurrentPlayer() {
        return players[round % NUM_PLAYERS];
    }

    public boolean placeWorker(int playerIndex, int workerIndex, int x, int y) {
        if (playerIndex < 0 || playerIndex >= NUM_PLAYERS) {
            return false;
        }
        Player player = players[playerIndex];
        return player.placeWorker((workerIndex), grid.getCell(x, y));
    }

    public Grid getGrid() {
        return grid;
    }

    public Player[] getPlayers() {
        return players;
    }

}
