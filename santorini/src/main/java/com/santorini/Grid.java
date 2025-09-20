package com.santorini;

public class Grid {
    private Cell[][] cells;
    private static final int GRID_WIDTH = 5;
    private static final int GRID_HEIGHT = 5;

    public Grid() {
        cells = new Cell[GRID_WIDTH][GRID_HEIGHT];
        for (int x = 0; x < GRID_WIDTH; x++) {
            for (int y = 0; y < GRID_HEIGHT; y++) {
                cells[x][y] = new Cell(x, y);
            }
        }
    }

    public Cell getCell(int x, int y) {
        if (x < 0 || x >= GRID_WIDTH || y < 0 || y >= GRID_HEIGHT) {
            return null;
        }
        return cells[x][y];
    }

}
