import React from 'react';
import { Cell } from './game';

interface Props {
  cell: Cell
  lastClickedIndex: number | null;
}

class BoardCell extends React.Component<Props> {
  /**
   * rendertower will render the tower in the cell as a string.
   * @return A string representing the tower.
   */
  rendertower(): string {
    const height = this.props.cell.height;
    const occupant = this.props.cell.occupant;
    if (height === 4) {
      return '[X]';
    }
    let towerStr = '['.repeat(height);
    if (occupant) {
      towerStr += occupant;
    } else {
      towerStr += '.';
    }
    towerStr += ']'.repeat(height);
    return towerStr;
  }

  render(): React.ReactNode {
    const x = this.props.cell.x;
    const y = this.props.cell.y;

    return (
      <div id={`cell_${x}_${y}`} className={`cell ${this.props.cell.isSelectable ? 'selectable' : ''} ${this.props.lastClickedIndex === x * 5 + y ? 'last-clicked' : ''}`}>
        {this.rendertower()}
      </div>
    );
  }
}

export default BoardCell;