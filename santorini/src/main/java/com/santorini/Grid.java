package com.santorini;

import java.util.ArrayList;
import java.util.List;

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

    /**
     * Returns a view representation of the grid.
     * 
     * @return A list of {@link CellView} objects representing the grid's state.
     */
    public List<CellView> getView() {
        List<CellView> gridView = new ArrayList<>();
        for (int x = 0; x < GRID_WIDTH; x++) {
            for (int y = 0; y < GRID_HEIGHT; y++) {
                gridView.add(cells[x][y].getView());
            }
        }
        return gridView;
    }

    /**
     * Resets all cells to be non-selectable.
     */
    public void resetSelectableCells() {
        for (int x = 0; x < GRID_WIDTH; x++) {
            for (int y = 0; y < GRID_HEIGHT; y++) {
                cells[x][y].setIsSelectable(false);
            }
        }
    }

    public static int getGridWidth() {
        return GRID_WIDTH;
    }

    public static int getGridHeight() {
        return GRID_HEIGHT;
    }
}
