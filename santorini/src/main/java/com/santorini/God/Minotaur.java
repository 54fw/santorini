package com.santorini.God;

import java.util.List;
import com.santorini.Cell;
import com.santorini.Grid;
import com.santorini.Worker;

public class Minotaur implements GodCard {

    @Override
    public List<Cell> getValidMoveCells(List<Cell> baseValidCells, Cell fromCell, Grid grid) {
        List<Cell> validCells = baseValidCells;
        int fromX = fromCell.getX();
        int fromY = fromCell.getY();
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                int adjX = fromX + dx;
                int adjY = fromY + dy;
                Cell adjacentCell = grid.getCell(adjX, adjY);
                if (adjacentCell == null || !adjacentCell.isOccupied() || adjacentCell == fromCell
                        || adjacentCell.getHeight() > fromCell.getHeight() + 1) {
                    continue;
                }
                int pushX = adjX + dx;
                int pushY = adjY + dy;
                Cell pushCell = grid.getCell(pushX, pushY);
                String occupantName = adjacentCell.getOccupant().getName();
                String moverName = fromCell.getOccupant().getName();
                String occupantPlayerId = occupantName.split("_")[0];
                String moverPlayerId = moverName.split("_")[0];
                boolean samePlayer = occupantPlayerId.equals(moverPlayerId);
                if (pushCell != null && !pushCell.isOccupied() && pushCell.getHeight() < Cell.getMaxHeight()
                        && !samePlayer) {
                    validCells.add(adjacentCell);
                }

            }
        }
        return validCells;
    }

    @Override
    public void afterMove(Cell from, Cell to, Grid grid) {
        if (!from.isOccupied()) {
            return;
        }
        int fromX = from.getX();
        int fromY = from.getY();
        int toX = to.getX();
        int toY = to.getY();
        int dx = toX - fromX;
        int dy = toY - fromY;
        Cell pushCell = grid.getCell(toX + dx, toY + dy);
        Worker occupant = to.getOccupant();
        occupant.moveToWithoutCheck(pushCell);
        Worker mover = from.getOccupant();
        mover.moveTo(to);
    }
}
