package com.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class WorkerBuildTest {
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
    void testBuildSuccess() {
        Cell start = grid.getCell(0, 0);
        Cell target = grid.getCell(0, 1);

        start.setOccupant(worker);
        worker.setCell(start);
        boolean result = worker.build(target);
        assertTrue(result);
        assertEquals(1, target.getHeight());
    }

    @Test
    void testBuildFail() {
        Cell start = grid.getCell(0, 0);
        start.setOccupant(worker);
        worker.setCell(start);
        Cell target;

        // too high
        target = grid.getCell(1, 0);
        for (int i = 0; i < Cell.getMaxHeight(); i++) {
            target.buildHeight();
        }

        boolean result = worker.build(target);

        assertFalse(result);
        assertEquals(Cell.getMaxHeight(), target.getHeight());
    }
}
