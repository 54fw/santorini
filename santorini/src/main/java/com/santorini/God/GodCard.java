package com.santorini.God;

import java.util.List;

import com.santorini.Cell;
import com.santorini.Grid;
import com.santorini.Player;
import com.santorini.Worker;

public interface GodCard {

    default String getName() {
        return this.getClass().getSimpleName();
    }

    default boolean checkWin(boolean baseWin) {
        return baseWin;
    }

    default List<Cell> getValidMoveCells(List<Cell> baseValidCells, Cell fromCell, Grid grid) {
        return baseValidCells;
    }

    default List<Cell> getValidBuildCells(List<Cell> baseValidCells, Cell fromCell, Grid grid) {
        return baseValidCells;
    }

    default void afterMove(Cell from, Cell to, Grid grid) {
    }

    default Boolean hasExtraBuildPhase(List<Cell> validBuildCells, Cell currentCell) {
        return false;
    }

}
