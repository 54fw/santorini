import React from 'react';
import './App.css'; // import the css file to enable your styles.
import { GameState, Cell } from './game';
import BoardCell from './Cell';

/**
 * Define the type of the props field for a React component
 */
interface Props { }

/**
 * Using generics to specify the type of props and state.
 * props and state is a special field in a React component.
 * React will keep track of the value of props and state.
 * Any time there's a change to their values, React will
 * automatically update (not fully re-render) the HTML needed.
 * 
 * props and state are similar in the sense that they manage
 * the data of this component. A change to their values will
 * cause the view (HTML) to change accordingly.
 * 
 * Usually, props is passed and changed by the parent component;
 * state is the internal value of the component and managed by
 * the component itself.
 */
class App extends React.Component<Props, GameState> {
  private initialized: boolean = false;

  /**
   * @param props has type Props
   */
  constructor(props: Props) {
    super(props);
    /**
     * Initialize the state.
     */
    this.state = {
      cells: [],
      currentPlayer: null,
      winner: null,
      lastClickedIndex: null
    };
  }

  /**
   * newGame will start a new game by calling the backend /newgame API.
   * It will update the state of the component with the response from
   * the backend.
   * @return void
   */

  newGame = async () => {
    const response = await fetch('/newgame');
    const json = await response.json();
    this.setState({ cells: json['cells'], currentPlayer: json['currentPlayer'], winner: json['winner'], lastClickedIndex: null });
    // check cells.selectable
  }

  /**
   * play will play at position (x, y) by calling the backend /play API.
   * It will update the state of the component with the response from
   * the backend.
   * @param x The x coordinate of the cell to play.
   * @param y The y coordinate of the cell to play.
   * @return A mouse event handler that performs the play action.
   */
  play(x: number, y: number): React.MouseEventHandler {
    return async (e) => {
      // prevent the default behavior on clicking a link; otherwise, it will jump to a new page.
      e.preventDefault();
      const response = await fetch(`/play?x=${x}&y=${y}`)
      const json = await response.json();
      this.setState({ cells: json['cells'], currentPlayer: json['currentPlayer'], winner: json['winner'], lastClickedIndex: x * 5 + y });
    }
  }

  /**
    * createCell will create a BoardCell component for the given cell.
    * If the cell is selectable, it will wrap the BoardCell component
    * with a div that has an onClick handler to perform the play action.
    * @param cell The cell data.
    * @param index The index of the cell in the cells array.
    * @return A React node representing the cell.
   */
  createCell(cell: Cell, index: number): React.ReactNode {
    if (cell.isSelectable) {
      return (
        <div key={index} onClick={this.play(cell.x, cell.y)}>
          <BoardCell cell={cell} lastClickedIndex={this.state.lastClickedIndex}></BoardCell>
        </div>


      )
    }
    return (

      <div key={index}>
        <BoardCell cell={cell} lastClickedIndex={this.state.lastClickedIndex}></BoardCell>
      </div>

    );
  }

  /**
    * renderInstructions will render the instructions based on the current state.
    * @return A React node representing the instructions.
   */
  renderInstructions(): React.ReactNode {
    const { currentPlayer, winner } = this.state;

    if (winner) {
      return (
        <div id="instructions">
          <p>Winner: {winner}. Click "New Game" to start a new game.</p>
        </div>
      );
    }

    if (currentPlayer) {
      return (
        <div id="instructions">
          <p>Current player: {currentPlayer}</p>
        </div>
      );
    }

    return (
      <div id="instructions">
        <p>Click "New Game" to start the game.</p>
      </div>
    );
  }

  /**
    * renderLegend will render the legend for the game.
    * @return A React node representing the legend.
   */
  renderLegend(): React.ReactNode {
    return (
      <div id="legend">
        <p><strong>Legend</strong></p>
        <ul>
          <li><code>[]</code> indicates the tower height.</li>
          <li><code>[X]</code> means the cell has a dome.</li>
          <li>A cell with a yellow border is the last selected cell.</li>
          <li>A blue cell is clickable.</li>
        </ul>
      </div>
    );
  }

  /**
   * componentDidMount is a lifecycle method that is called
   * after the component is mounted (inserted into the tree).
   * It is a good place to initiate API calls.
   */
  componentDidMount(): void {
    if (!this.initialized) {
      this.newGame();
      this.initialized = true;
    }
  }

  /**
    * render will render the component.
    * @return A React node representing the component.
   */
  render(): React.ReactNode {
    return (
      <div className="app">

        {this.renderInstructions()}

        <div id="main-area">
          {this.renderLegend()}
          <div id="board">
            {this.state.cells.map((cell, i) => this.createCell(cell, i))}
          </div>
        </div>

        <div id="bottombar">
          <button onClick={this.newGame}>New Game</button>
        </div>
      </div>
    );
  }
}

export default App;
