package com.santorini.God;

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

    default void afterMove(Cell from, Cell to) {
    }
}
