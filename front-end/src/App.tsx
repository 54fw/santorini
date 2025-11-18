import React from 'react';
import './App.css'; // import the css file to enable your styles.
import { AppState, Cell } from './game';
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
class App extends React.Component<Props, AppState> {
  private initialized: boolean = false;

  /**
   * @param props has type Props
   */
  constructor(props: Props) {
    super(props);
    /**
     * Initialize the state.
     */
    // create a 5*5 grid of cells with height 0 and no occupant
    const cells: Cell[] = [];
    for (let i = 0; i < 5; i++) {
      for (let j = 0; j < 5; j++) {
        cells.push({ height: 0, occupant: null, x: i, y: j, isSelectable: false });
      }
    }
    this.state = {
      cells: cells,
      currentPlayer: null,
      winner: null,
      lastClickedIndex: null,
      player1God: "",
      player2God: "",
      isGodPowerAvailable: false,
    };
  }

  /**
   * newGame will start a new game by calling the backend /newgame API.
   * It will update the state of the component with the response from
   * the backend.
   * @return void
   */

  newGame = async () => {
    //send gd1 and god2 as parameters
    const param = `?god1=${this.state.player1God}&god2=${this.state.player2God}`;
    const response = await fetch(`/newgame${param}`);
    const json = await response.json();
    this.setState({ cells: json['cells'], currentPlayer: json['currentPlayer'], winner: json['winner'], lastClickedIndex: null });
    // check cells.selectable
  }

  cleanSetting = () => {
    const cells: Cell[] = this.state.cells.map((cell) => ({
      ...cell,
      height: 0,
      occupant: null,
      isSelectable: false,
    }));
    this.setState({ player1God: "", player2God: "", cells: cells, currentPlayer: null, winner: null, lastClickedIndex: null });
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
      const response = await fetch(`/play?x=${x}&y=${y}`);
      const json = await response.json();
      this.setState({ cells: json['cells'], currentPlayer: json['currentPlayer'], winner: json['winner'], lastClickedIndex: x * 5 + y, isGodPowerAvailable: json['isGodPowerAvailable'] });
    }
  }

  passGodPower = async () => {
    const response = await fetch(`/pass`);
    const json = await response.json();
    this.setState({ cells: json['cells'], currentPlayer: json['currentPlayer'], winner: json['winner'], isGodPowerAvailable: false });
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
        <div key={index} onClick={this.play(cell.x, cell.y)} >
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

  handlePlayer1GodChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    this.setState({ player1God: e.target.value },
      () => {
        if (this.state.player1God && this.state.player2God) {
          this.newGame();
        }
      }
    );
  };

  handlePlayer2GodChange = (e: React.ChangeEvent<HTMLSelectElement>) => {
    this.setState({ player2God: e.target.value },
      () => {
        if (this.state.player1God && this.state.player2God) {
          this.newGame();
        }
      }
    );
  };

  /**
    * renderGodSelector will render the god selection dropdowns for both players.
    * @return A React node representing the god selector.
   */
  renderGodSelector(): React.ReactNode {
    const gods = ['Demeter', 'Hephaestus', 'Minotaur', 'Pan', 'default'];

    return (
      <div id="god-selector">
        <div className="god-row">
          <label>
            Player 1 god:&nbsp;
            <select
              value={this.state.player1God}
              onChange={this.handlePlayer1GodChange}
            >
              <option value="">Select a god…</option>
              {gods.map((god) => (
                <option key={god} value={god}>
                  {god}
                </option>
              ))}
            </select>
          </label>
        </div>

        <div className="god-row">
          <label>
            Player 2 god:&nbsp;
            <select
              value={this.state.player2God}
              onChange={this.handlePlayer2GodChange}
            >
              <option value="">Select a god…</option>
              {gods.map((god) => (
                <option key={god} value={god}>
                  {god}
                </option>
              ))}
            </select>
          </label>
        </div>
      </div>
    );
  }

  /**
    * renderInstructions will render the instructions based on the current state.
    * @return A React node representing the instructions.
   */
  renderInstructions(): React.ReactNode {
    const { currentPlayer, winner, player1God, player2God, isGodPowerAvailable } = this.state;

    if (!player1God || !player2God) {
      return (
        <div id="instructions">
          <p>Please select gods for both players to start the game.</p>
          {this.renderGodSelector()}
        </div>
      );
    }
    if (winner) {
      return (
        <div id="instructions">
          <p>Winner: {winner}. Click "New Game" to start a new game.</p>
        </div>
      );
    }

    if (isGodPowerAvailable) {
      return (
        <div id="instructions">
          <p>Current player: {currentPlayer} ({currentPlayer === 'P1' ? player1God : player2God})</p>
          <p>Your god power is available!</p>
          <button onClick={() => this.passGodPower()}> pass god power </button>
        </div>
      );
    }
    if (currentPlayer) {
      return (
        <div id="instructions">
          <p>Current player: {currentPlayer} ({currentPlayer === 'P1' ? player1God : player2God})</p>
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
          <button onClick={this.cleanSetting}>New Game</button>
        </div>
      </div>
    );
  }
}

export default App;
