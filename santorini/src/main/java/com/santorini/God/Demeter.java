package com.santorini.God;

import java.util.List;

import com.santorini.Cell;
import com.santorini.Grid;

public class Demeter implements GodCard {
    private Cell firstBuildCell = null;

    @Override
    public Boolean hasExtraBuildPhase(List<Cell> validBuildCells, Cell current) {
        if (firstBuildCell == null && validBuildCells.size() > 1) {
            firstBuildCell = current;
            return true;
        } else {
            firstBuildCell = null;
            return false;
        }
    }

    @Override
    public List<Cell> getValidBuildCells(List<Cell> baseValidCells, Cell fromCell, Grid grid) {
        if (firstBuildCell != null) {
            baseValidCells.remove(firstBuildCell);
        }
        return baseValidCells;
    }
}
