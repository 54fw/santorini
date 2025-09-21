# Justification for handling state
Below, describe where you stored each of the following states and justify your answers with design principles/goals/heuristics/patterns. Discuss the alternatives and trade-offs you considered during your design process.

## Players
Stored in: Game.

## Current player
Stored in: Game.

## Worker locations
Stored in: Cell.

## Towers (Cells)
Stored in: Grid.

## Winner
Stored in: Game.

## Design goals/principles/heuristics considered
- High Cohesion / Single Responsibility: Each class only stores and manages state relevant to its own responsibility.

- Low Coupling: Avoid spreading related state across unrelated classes.

- Controller pattern: Let Game coordinate high-level flow (turns, win condition).

- Simplicity over over-engineering: Keep towers in Cell instead of introducing a separate Tower class, since extra indirection is not necessary here.
## Alternatives considered and analysis of trade-offs
- Players in Board: Would couple player management with spatial logic, breaking cohesion.

- Current player flag in Player: Each player storing isTurn would duplicate state and complicate switching turns. Centralizing in Game is simpler and less error-prone.

- Worker locations only in Worker: Would make checking cell occupancy expensive (requires scanning all workers). Using Cell.occupant provides faster validation.

- Towers as separate Tower class: More extensible, but adds complexity and indirection without much gain for this project. Keeping tower state in Cell is simpler.

- Winner flag in Player: Risk of multiple players having hasWon = true. Storing winner in Game guarantees consistency.