package uttt.game;

import uttt.UTTTFactory;
import uttt.utils.Symbol;

public class Simulator implements SimulatorInterface {

    private BoardInterface[] boards;// boards
    private Symbol csymbol;// currentsymbol
    private int nextBoardIndex = -1;

    public Simulator() {
        this.csymbol = csymbol;
        this.nextBoardIndex = nextBoardIndex;
        this.boards = new BoardInterface[9];
        for (int i = 0; i < 9; i++) {
            this.boards[i] = UTTTFactory.createBoard();
        }

    }

    @Override
    public void run(PlayerInterface playerOne, PlayerInterface playerTwo, UserInterface ui)
            throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'run'");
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isGameOver'");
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getWinner'");
    }

}
