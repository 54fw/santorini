package com.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CellTest {
    private Game game;
    private Grid grid;
    private Worker worker;

    @BeforeEach
    void setUp() {
        game = new Game("A", "B", "DefaultGod", "DefaultGod");
        grid = game.getGrid();
        worker = new Worker("A", 0);
    }

    @Test
    void testCellIsOccupied() {
        Cell cell = grid.getCell(0, 0);
        assertFalse(cell.isOccupied());
        cell.setOccupant(worker);
        assertTrue(cell.isOccupied());
    }
}
