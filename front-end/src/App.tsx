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
   * Use arrow function, i.e., () => {} to create an async function,
   * otherwise, 'this' would become undefined in runtime. This is
   * just an issue of Javascript.
   */

  newGame = async () => {
    const response = await fetch('/newgame');
    const json = await response.json();
    this.setState({ cells: json['cells'], currentPlayer: json['currentPlayer'], winner: json['winner'], lastClickedIndex: null });
    // check cells.selectable
  }

  /**
   * play will generate an anonymous function that the component
   * can bind with.
   * @param x 
   * @param y 
   * @returns 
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


  componentDidMount(): void {
    if (!this.initialized) {
      this.newGame();
      this.initialized = true;
    }
  }

  render(): React.ReactNode {
    return (
      <div className="app">

        {this.renderInstructions()}

        <div id="board">
          {this.state.cells.map((cell, i) => this.createCell(cell, i))}
        </div>

        <div id="bottombar">
          <button onClick={this.newGame}>New Game</button>
        </div>
      </div>
    );
  }
}

export default App;
