package com.santorini.God;

import java.util.List;

import com.santorini.Cell;

public class Hephaestus implements GodCard {
    private static final int MAX_POWER_HEIGHT = 3;
    private Cell lastBuiltCell = null;

    @Override
    public Boolean hasExtraBuildPhase(java.util.List<Cell> validBuildCells, Cell currentCell) {

        if (currentCell == null) {
            lastBuiltCell = null;
            return false;
        }
        if (lastBuiltCell == null && currentCell.getHeight() < MAX_POWER_HEIGHT) {
            lastBuiltCell = currentCell;
            return true;
        } else {
            lastBuiltCell = null;
            return false;
        }
    }

    @Override
    public List<Cell> getValidBuildCells(List<Cell> baseValidCells, Cell fromCell) {
        if (lastBuiltCell != null) {
            baseValidCells.clear();
            baseValidCells.add(lastBuiltCell);
        }
        return baseValidCells;
    }

}
