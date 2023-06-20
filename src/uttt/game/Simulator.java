package uttt.game;

import uttt.UTTTFactory;
import uttt.utils.Move;
import uttt.utils.Symbol;

public class Simulator implements SimulatorInterface {

    private BoardInterface[] boards;// boards
    private Symbol csymbol;// currentsymbol
    private int nextBoardIndex;

    public Simulator() {
        this.csymbol = csymbol;
        this.nextBoardIndex = -1;
        this.boards = new BoardInterface[9];
        for (int i = 0; i < 9; i++) {
            this.boards[i] = UTTTFactory.createBoard();
        }

    }

    private boolean isBoardEmptyBoard() {// check to see if the UTTT board is fully empty
        // board each element is checked to see if empty, if empty count is increased,
        // count must be 9 for empty board
        // true for empty board in case of false board is simply not empty
        int count = 0;
        for (int i = 0; i < 9; ++i) {
            if (this.boards[i].getWinner() == Symbol.EMPTY && this.boards[i] != null) {
                if (!(this.boards[i].isClosed()))
                    count++;
            }
        }
        if (count == 9) {// COMPLETE EMPTY UTTT BOARD
            return true;
        } else if (count > 0) {// SOME EMPTY SPACE ON BOARD OF BOARDS
            return true;
        } else {
            return false;// TIE NO SPACE ON ALL BOARDS
        }

    }

    private boolean RowsWinCircleBoard() {
        for (int i = 0; i < 9; i = i + 3) {
            if (this.boards[i].getWinner() == Symbol.CIRCLE && this.boards[i + 1].getWinner() == Symbol.CIRCLE
                    && this.boards[i + 2].getWinner() == Symbol.CIRCLE) {
                return true;
            }
        }
        return false;
    }

    private boolean RowsWinCrossBoard() {
        for (int i = 0; i < 9; i = i + 3) {
            if (this.boards[i].getWinner() == Symbol.CROSS && this.boards[i + 1].getWinner() == Symbol.CROSS
                    && this.boards[i + 2].getWinner() == Symbol.CROSS) {
                return true;
            }
        }
        return false;
    }

    private boolean ColsWinCircleBoard() {
        for (int i = 0; i < 3; i++) {
            if (this.boards[i].getWinner() == Symbol.CIRCLE && this.boards[i + 3].getWinner() == Symbol.CIRCLE
                    && this.boards[i + 6].getWinner() == Symbol.CIRCLE) {
                return true;
            }
        }
        return false;
    }

    private boolean ColsWinCrossBoard() {
        for (int i = 0; i < 3; i++) {
            if (this.boards[i].getWinner() == Symbol.CROSS && this.boards[i + 3].getWinner() == Symbol.CROSS
                    && this.boards[i + 6].getWinner() == Symbol.CROSS) {
                return true;
            }
        }
        return false;
    }

    private boolean DiagWinCrossBoard() {
        if ((this.boards[0].getWinner() == Symbol.CROSS && this.boards[4].getWinner() == Symbol.CROSS
                && this.boards[8].getWinner() == Symbol.CROSS)
                || (this.boards[2].getWinner() == Symbol.CROSS && this.boards[4].getWinner() == Symbol.CROSS
                        && this.boards[6].getWinner() == Symbol.CROSS)) {
            return true;
        }
        return false;
    }

    private boolean DiagWinCircleBoard() {
        if ((this.boards[0].getWinner() == Symbol.CIRCLE && this.boards[4].getWinner() == Symbol.CIRCLE
                && this.boards[8].getWinner() == Symbol.CIRCLE)
                || (this.boards[2].getWinner() == Symbol.CIRCLE && this.boards[4].getWinner() == Symbol.CIRCLE
                        && this.boards[6].getWinner() == Symbol.CIRCLE)) {
            return true;
        }
        return false;
    }

    @Override
    public void run(PlayerInterface playerOne, PlayerInterface playerTwo, UserInterface ui)
            throws IllegalArgumentException {
        // Set up the game
        SimulatorInterface game = UTTTFactory.createSimulator();

        if (this.isGameOver()) {
            throw new IllegalArgumentException("Cannot make a move, game is already over");
        }

        if (playerOne == null || playerTwo == null) {
            throw new IllegalArgumentException("PlayerInterface's cannot be null");
        }

        if (ui == null) {
            throw new IllegalArgumentException("UserInterface cannot be null");
        }

        // Get the symbols of the players
        Symbol symbol1 = playerOne.getSymbol();
        Symbol symbol2 = playerTwo.getSymbol();
        Symbol currentplayersymbol = symbol1;
        Move currentplayermove;// = playerOne.getPlayerMove(this, ui);
        setCurrentPlayerSymbol(currentplayersymbol);
        ui.updateScreen(this);
        while (!isGameOver()) {
            ui.updateScreen(this);
            // SInce symbol changes, we neeed to change the move too, so that's important
            // Get the move for the next player
            currentplayermove = (currentplayersymbol == symbol1) ? playerOne.getPlayerMove(game, ui)// lazy because
                                                                                                    // double if is
                                                                                                    // weird so why not
                    : playerTwo.getPlayerMove(this, ui);
            // ui.updateScreen(this);
            // Handle null player move, which shouldn't happen but nevertheless
            if (currentplayermove == null) {
                throw new IllegalArgumentException("Invalid player move: null");
            }
            int boardIndex = currentplayermove.getBoardIndex();
            int markIndex = currentplayermove.getMarkIndex();
            ui.updateScreen(this);

            // Check if the move is possible, if move is not possible, run in loop, till
            // player chooses a possible move
            if (!this.isMovePossible(boardIndex, markIndex)) {
                while (!this.isMovePossible(boardIndex, markIndex)) {
                    ui.updateScreen(this);
                    currentplayermove = ui.getUserMove();
                    boardIndex = currentplayermove.getBoardIndex();
                    markIndex = currentplayermove.getMarkIndex();
                }
            }
            // Set the mark and get the result of it
            // boolean markSet =
            this.setMarkAt(currentplayersymbol, boardIndex, markIndex);
            // Update the user interface
            ui.updateScreen(this);

            // Update the user interface
            ui.updateScreen(this);
            if (isGameOver()) {
                break;
            }

            // Change current player symbol, if it is old symbol it switches to symbol 2
            // which would be O if
            currentplayersymbol = (currentplayersymbol == symbol1) ? symbol2 : symbol1;// lazy operator because i hate
                                                                                       // if statements
            setCurrentPlayerSymbol(currentplayersymbol);
            ui.updateScreen(this);

        }
        ui.updateScreen(this);
        Symbol winner = getWinner();// get the winner
        ui.showGameOverScreen(winner);
    }

    @Override
    public BoardInterface[] getBoards() {
        return this.boards;

    }

    @Override
    public void setBoards(BoardInterface[] boards) throws IllegalArgumentException {
        if (boards == null) {
            throw new IllegalArgumentException("Boards itself cannot be null");
        }
        if (boards.length == 9) {
            for (int i = 0; i < boards.length; i++) {
                if (boards[i] == null)
                    throw new IllegalArgumentException("Board cannot be null");
            }
            this.boards = boards;
        } else {
            throw new IllegalArgumentException("Length of Array of boards greater than 9");
        }
    }

    @Override
    public Symbol getCurrentPlayerSymbol() {
        return this.csymbol;
    }

    @Override
    public void setCurrentPlayerSymbol(Symbol symbol) throws IllegalArgumentException {
        if (symbol == null) {
            throw new IllegalArgumentException("Symbol cannot be null");
        }
        if (!(symbol == Symbol.CIRCLE || symbol == Symbol.CROSS || symbol == Symbol.EMPTY)) {
            throw new IllegalArgumentException("Invalid symbol");
        }
        this.csymbol = symbol;
    }

    @Override
    public boolean setMarkAt(Symbol symbol, int boardIndex, int markIndex) throws IllegalArgumentException {
        if (symbol == null) {
            throw new IllegalArgumentException("Null cannot be set as symbol");
        }
        if (this.csymbol != symbol) {
            throw new IllegalArgumentException("Not current symbol ");
        }
        if (markIndex < 0 || markIndex >= 9 || boardIndex < 0 || boardIndex >= 9) {
            throw new IllegalArgumentException("MarkIndex and boardindex is not in range");
        }
        if (this.nextBoardIndex != boardIndex && this.nextBoardIndex != -1) {
            return false;
        }

        if (this.boards[boardIndex].getMarks()[markIndex].getSymbol() == Symbol.EMPTY) {
            this.boards[boardIndex].getMarks()[markIndex] = UTTTFactory.createMark(symbol, markIndex);
            if (this.boards[markIndex].isClosed()) {
                setIndexNextBoard(-1); // Set nextBoardIndex to -1 for a free move
            } else {
                setIndexNextBoard(markIndex);
            }

            return true;
        } else {
            return false;
        }

    }

    @Override
    public int getIndexNextBoard() {
        return this.nextBoardIndex;
    }

    @Override
    public void setIndexNextBoard(int index) throws IllegalArgumentException {
        if (index < -1 || index >= 9) {
            throw new IllegalArgumentException("Index not in range");
        }
        this.nextBoardIndex = index;

    }

    @Override
    public boolean isGameOver() {
        // CASE 1: BOARD IS WON ROWS
        // CASE 2: BOARD IS WON COLUMNS
        // CASE 3: BOARD IS WON DIAGNOL
        // CASE 4: BOARD IS FULL EMPTY

        if ((RowsWinCircleBoard() || RowsWinCrossBoard() || ColsWinCircleBoard() || ColsWinCrossBoard()
                || DiagWinCircleBoard()
                || DiagWinCrossBoard()) == true) {
            return true;// rows/columns have been won
        }
        if (isBoardEmptyBoard() == true) {
            return false; // two cases are covered here, first board is fully empty|| second board has any
                          // empty
                          // mark
        } else {
            return true;// board is tied
        }
    }

    @Override
    public boolean isMovePossible(int boardIndex) throws IllegalArgumentException {
        if (boardIndex < 0 || boardIndex >= 9) {
            throw new IllegalArgumentException("Index not in range");
        }

        if (boardIndex != this.nextBoardIndex && this.nextBoardIndex != -1) {
            return false;
        }

        boolean result = boards[boardIndex].isClosed();
        if (result == true)
            return false;
        else {
            return true;
        }

    }

    @Override
    public boolean isMovePossible(int boardIndex, int markIndex) throws IllegalArgumentException {
        if (markIndex < 0 || markIndex >= 9 || boardIndex < 0 || boardIndex >= 9) {
            throw new IllegalArgumentException("MarkIndex and boardindex is not in range");
        }

        if (boardIndex != this.nextBoardIndex && this.nextBoardIndex != -1) {
            return false;
        }

        boolean result = isMovePossible(boardIndex);
        if (result == true) {
            if (this.boards[boardIndex].getMarks()[markIndex].getSymbol() == Symbol.EMPTY) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }

    }

    @Override
    public Symbol getWinner() {

        if ((RowsWinCircleBoard() || ColsWinCircleBoard() || DiagWinCircleBoard()) == true) {
            return Symbol.CIRCLE;// rows/columns have been won
        }
        if ((RowsWinCrossBoard() || ColsWinCrossBoard() || DiagWinCrossBoard()) == true) {
            return Symbol.CROSS;// rows/columns have been won
        }

        if (isBoardEmptyBoard() == true) {
            return Symbol.EMPTY; // two cases are covered here, first board is fully empty, board has any empty
            // mark
        } else {
            return Symbol.EMPTY;// Board is full which mean tie
        }

    }

}
