interface GameState {
  cells: Cell[];
  currentPlayer: string | null;
  winner: string | null;
  lastClickedIndex: number | null;
}

interface Cell {
  height: number;
  occupant: string | null;
  x: number;
  y: number;
  isSelectable: boolean;
}

export type { GameState, Cell }