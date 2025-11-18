interface AppState extends GameState {
  lastClickedIndex: number | null;
  player1God: string;
  player2God: string;
  isGodPowerAvailable: boolean;
  isGodPowerUsed: boolean;
}

interface GameState {
  cells: Cell[];
  currentPlayer: string | null;
  winner: string | null;
}

interface Cell {
  height: number;
  occupant: string | null;
  x: number;
  y: number;
  isSelectable: boolean;
}

export type { GameState, Cell, AppState };