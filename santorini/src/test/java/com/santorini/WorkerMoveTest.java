package com.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

public class WorkerMoveTest {
    private Game game;
    private Grid grid;
    private Worker worker;

    @BeforeEach
    void setUp() {
        game = new Game("A", "B");
        grid = game.getGrid();
        worker = new Worker();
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
    void testMoveToInvalidCellNotNeighbour() {
        Cell start = grid.getCell(0, 0);
        start.setOccupant(worker);
        worker.setCell(start);

        Cell invalid = grid.getCell(1, 2); // not adjacent
        boolean result = worker.moveTo(invalid);

        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertNull(invalid.getOccupant());
        assertEquals(start, worker.getCell());
    }

    @Test
    void testMoveToInvalidCellTooHigh() {
        Cell start = grid.getCell(0, 0);
        start.setOccupant(worker);
        worker.setCell(start);

        Cell invalid = grid.getCell(0, 1);
        invalid.setHeight(2); // higher than allowed step-up
        boolean result = worker.moveTo(invalid);

        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertNull(invalid.getOccupant());
        assertEquals(start, worker.getCell());
    }

    @Test
    void testMoveToInvalidCellSameCell() {
        Cell start = grid.getCell(0, 0);
        start.setOccupant(worker);
        worker.setCell(start);

        Cell invalid = start; // same position
        boolean result = worker.moveTo(invalid);

        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertEquals(start, worker.getCell());
    }

    @Test
    void testMoveToInvalidCellHasDome() {
        Cell start = grid.getCell(0, 0);
        start.setOccupant(worker);
        worker.setCell(start);

        Cell invalid = grid.getCell(0, 1);
        invalid.setHeight(Cell.getMaxHeight()); // dome present
        boolean result = worker.moveTo(invalid);

        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertNull(invalid.getOccupant());
        assertEquals(start, worker.getCell());
    }

    @Test
    void testMoveToInvalidCellOccupied() {
        Cell start = grid.getCell(0, 0);
        start.setOccupant(worker);
        worker.setCell(start);

        Cell invalid = grid.getCell(0, 1);
        invalid.setOccupant(new Worker()); // already occupied
        boolean result = worker.moveTo(invalid);

        assertFalse(result);
        assertEquals(worker, start.getOccupant());
        assertEquals(start, worker.getCell());
    }
}
