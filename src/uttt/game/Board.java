package uttt.game;

import uttt.UTTTFactory;
import uttt.utils.Symbol;

public class Board implements BoardInterface {

    private MarkInterface[] marks;

    public Board() {
        this.marks = new MarkInterface[9];
        for (int i = 0; i < 9; i++) {
            this.marks[i] = UTTTFactory.createMark(Symbol.EMPTY, i);
        }
    }

    private boolean isBoardEmpty() {// check to see if board is fully empty
        // board each element is checked to see if empty, if empty count is increased,
        // count must be 9 for empty board
        // true for empty board in case of false board is simply not empty
        int count = 0;
        for (int i = 0; i < 9; ++i) {
            if (this.marks[i].getSymbol() == Symbol.EMPTY && this.marks[i].getSymbol() != null) {
                count++;
            }
        }
        if (count == 9) {// COMPLETE EMPTY BOARD
            return true;
        } else if (count > 0) {// SOME EMPTY SPACE ON BOARD
            return true;
        } else {
            return false;// TIE NO SPACE ON BOARD
        }
    }

    private boolean RowsWinCircle() {
        for (int i = 0; i < 9; i = i + 3) {
            if (this.marks[i].getSymbol() == Symbol.CIRCLE && this.marks[i + 1].getSymbol() == Symbol.CIRCLE
                    && this.marks[i + 2].getSymbol() == Symbol.CIRCLE) {
                return true;
            }
        }
        return false;
    }

    private boolean RowsWinCross() {
        for (int i = 0; i < 9; i = i + 3) {
            if (this.marks[i].getSymbol() == Symbol.CROSS && this.marks[i + 1].getSymbol() == Symbol.CROSS
                    && this.marks[i + 2].getSymbol() == Symbol.CROSS) {
                return true;
            }
        }
        return false;
    }

    private boolean ColsWinCircle() {
        for (int i = 0; i < 3; i++) {
            if (this.marks[i].getSymbol() == Symbol.CIRCLE && this.marks[i + 3].getSymbol() == Symbol.CIRCLE
                    && this.marks[i + 6].getSymbol() == Symbol.CIRCLE) {
                return true;
            }
        }
        return false;
    }

    private boolean ColsWinCross() {
        for (int i = 0; i < 3; i++) {
            if (this.marks[i].getSymbol() == Symbol.CROSS && this.marks[i + 3].getSymbol() == Symbol.CROSS
                    && this.marks[i + 6].getSymbol() == Symbol.CROSS) {
                return true;
            }
        }
        return false;
    }

    private boolean DiagWinCross() {
        if ((this.marks[0].getSymbol() == Symbol.CROSS && this.marks[4].getSymbol() == Symbol.CROSS
                && this.marks[8].getSymbol() == Symbol.CROSS)
                || (this.marks[2].getSymbol() == Symbol.CROSS && this.marks[4].getSymbol() == Symbol.CROSS
                        && this.marks[6].getSymbol() == Symbol.CROSS)) {
            return true;
        }
        return false;
    }

    private boolean DiagWinCircle() {
        if ((this.marks[0].getSymbol() == Symbol.CIRCLE && this.marks[4].getSymbol() == Symbol.CIRCLE
                && this.marks[8].getSymbol() == Symbol.CIRCLE)
                || (this.marks[2].getSymbol() == Symbol.CIRCLE && this.marks[4].getSymbol() == Symbol.CIRCLE
                        && this.marks[6].getSymbol() == Symbol.CIRCLE)) {
            return true;
        }

        return false;
    }

    @Override
    public MarkInterface[] getMarks() {
        return this.marks;

    }

    @Override
    public void setMarks(MarkInterface[] marks) throws IllegalArgumentException {
        if (marks == null) {
            throw new IllegalArgumentException("Marks array cannot be null");
        }
        if (marks.length == 9) {
            for (int i = 0; i < marks.length; i++) {
                if (marks[i] == null)
                    throw new IllegalArgumentException("Mark cannot be null");
            }
            this.marks = marks;
        } else {
            throw new IllegalArgumentException("Length of Array of marks greater than 9");
        }
    }

    @Override
    public boolean setMarkAt(Symbol symbol, int markIndex) throws IllegalArgumentException {
        if (symbol != Symbol.EMPTY && symbol != Symbol.CIRCLE && symbol != Symbol.CROSS) {
            throw new IllegalArgumentException("Null cannot be set as symbol");
        }

        if (markIndex < 0 || markIndex >= 9) {
            throw new IllegalArgumentException("MarkIndex is not in range");
        }

        if (isClosed()) {
            return false;
        }

        if (this.marks[markIndex].getSymbol() == Symbol.EMPTY) {
            this.marks[markIndex] = UTTTFactory.createMark(symbol, markIndex);
            return true;
        } else {
            return false;
        }

    }

    @Override
    public boolean isClosed() {
        // ROWS WIN FOR CIRCLE AND CROSS

        if ((RowsWinCircle() || RowsWinCross() || ColsWinCircle() || ColsWinCross() || DiagWinCircle()
                || DiagWinCross()) == true) {
            return true;// rows/columns have been won
        }
        if (isBoardEmpty() == true) {
            return false; // two cases are covered here, first board is fully empty|| second board has any
                          // empty
                          // mark
        } else {
            return true;// board is tied
        }

    }

    @Override
    public boolean isMovePossible(int markIndex) throws IllegalArgumentException {
        if (markIndex < 9 && markIndex >= 0) {
            if (isClosed()) {
                return false;
            }
            if (this.marks[markIndex].getSymbol() != null) {
                if (this.marks[markIndex].getSymbol() == Symbol.EMPTY) {
                    return true;
                } else {
                    return false;
                }
            } else {
                throw new IllegalArgumentException("Mark is not in null and that is wrong");
            }
        } else {
            throw new IllegalArgumentException("MarkIndex is not in range");
        }
    }

    @Override
    public Symbol getWinner() {

        if ((RowsWinCircle() || ColsWinCircle() || DiagWinCircle()) == true) {
            return Symbol.CIRCLE;// rows/columns have been won
        }
        if ((RowsWinCross() || ColsWinCross() || DiagWinCross()) == true) {
            return Symbol.CROSS;// rows/columns have been won
        }

        if (isBoardEmpty() == true) {
            return Symbol.EMPTY; // two cases are covered here, first board is fully empty, board has any empty
            // mark
        } else {
            return Symbol.EMPTY;// Board is full which mean tie
        }

    }

}
