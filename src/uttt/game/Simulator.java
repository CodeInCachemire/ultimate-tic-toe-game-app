package uttt.game;

import uttt.UTTTFactory;
import uttt.utils.Symbol;

public class Simulator implements SimulatorInterface {

    private BoardInterface[] boards;

    public Simulator() {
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

        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getCurrentPlayerSymbol'");
    }

    @Override
    public void setCurrentPlayerSymbol(Symbol symbol) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setCurrentPlayerSymbol'");
    }

    @Override
    public boolean setMarkAt(Symbol symbol, int boardIndex, int markIndex) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setMarkAt'");
    }

    @Override
    public int getIndexNextBoard() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getIndexNextBoard'");
    }

    @Override
    public void setIndexNextBoard(int index) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setIndexNextBoard'");
    }

    @Override
    public boolean isGameOver() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isGameOver'");
    }

    @Override
    public boolean isMovePossible(int boardIndex) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isMovePossible'");
    }

    @Override
    public boolean isMovePossible(int boardIndex, int markIndex) throws IllegalArgumentException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isMovePossible'");
    }

    @Override
    public Symbol getWinner() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getWinner'");
    }

}
