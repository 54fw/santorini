package com.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Unit and Integration tests for Santorini project
 */
public class AppTest {
    private Game game;
    private Grid grid;
    private Player player;
    private Worker worker;

    @BeforeEach
    void setUp() {
        game = new Game("A", "B");
        grid = game.getGrid();
        player = new Player("Alice");
        worker = new Worker();

    }

    // ========== Unit Tests ==========

    @Test
    void testCellIsOccupied() {
        Cell cell = grid.getCell(0, 0);
        assertFalse(cell.isOccupied());
        cell.setOccupant(worker);
        assertTrue(cell.isOccupied());
    }

    @Test
    void testMoveToValidCell() {
        Cell start = grid.getCell(0, 0);
        Cell target = grid.getCell(0, 1);

        start.setOccupant(worker);
        worker.setCell(start);

        boolean result = worker.moveTo(target);

        assertTrue(result);
        assertNull(start.getOccupant());
        assertEquals(worker, target.getOccupant());
        assertEquals(target, worker.getCell());
    }

    @Test
    void testMoveToInvalidCell() {
        Cell start = grid.getCell(0, 0);
        Cell invalid;
        boolean result;
        start.setOccupant(worker);
        worker.setCell(start);

        // not neighbour
        invalid = grid.getCell(1, 2);
        result = worker.moveTo(invalid);
        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertNull(invalid.getOccupant());
        assertEquals(start, worker.getCell());

        // too high
        invalid = grid.getCell(0, 1);
        invalid.setHeight(2);
        result = worker.moveTo(invalid);
        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertNull(invalid.getOccupant());
        assertEquals(start, worker.getCell());

        // same cell
        invalid = start;
        result = worker.moveTo(invalid);
        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertEquals(start, worker.getCell());

        // has dome
        invalid = grid.getCell(0, 1);
        invalid.setHeight(Cell.getMaxHeight());
        result = worker.moveTo(invalid);
        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertNull(invalid.getOccupant());
        assertEquals(start, worker.getCell());

        // occupied

        invalid = grid.getCell(0, 1);
        invalid.setOccupant(new Worker());
        result = worker.moveTo(invalid);
        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertEquals(start, worker.getCell());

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
