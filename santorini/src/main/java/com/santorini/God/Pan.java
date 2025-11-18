package com.santorini.God;

import com.santorini.Cell;
import com.santorini.Grid;

public class Pan implements GodCard {
    private static final int WINNING_LEVEL_DIFF = 2;
    private int lastMoveHeightDiff = -1;

    @Override
    public void afterMove(Cell from, Cell to, Grid grid) {
        lastMoveHeightDiff = from.getHeight() - to.getHeight();
    }

    @Override
    public boolean checkWin(boolean baseWin) {
        if (baseWin) {
            return true;
        }
        return lastMoveHeightDiff >= WINNING_LEVEL_DIFF;
    }
}
