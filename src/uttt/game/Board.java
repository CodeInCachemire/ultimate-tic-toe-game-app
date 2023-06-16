package uttt.game;

import uttt.utils.Symbol;

public class Board implements BoardInterface {

    private MarkInterface[] marks = new MarkInterface[9];
    // private Symbol symbol;
    // private int markindex;

    public Board(MarkInterface[] marks) {
        this.marks = marks;
    }

    @Override
    public MarkInterface[] getMarks() {
        return this.marks;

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

    /*
     * private boolean isBoardNotFull() {
     * 
     * for (int i = 0; i < 9; ++i)
     * if (this.marks[i].getSymbol() != Symbol.EMPTY) {
     * return false;
     * }
     * return true;
     * 
     * }
     */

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

    @Override
    public void setMarks(MarkInterface[] marks) throws IllegalArgumentException {
        if (this.marks.length == 9) {
            for (int i = 0; i < this.marks.length; i++) {
                if (this.marks[i] == null)
                    throw new IllegalArgumentException("Mark cannot be null");
            }
            marks = this.marks;
        } else {
            throw new IllegalArgumentException("Length of Array of marks greater than 9");
        }
    }

    @Override
    public boolean setMarkAt(Symbol symbol, int markIndex) throws IllegalArgumentException {
        if (markIndex < 9 && markIndex >= 0) {
            if (this.marks[markIndex].getSymbol() == Symbol.EMPTY) {
                new Mark(symbol, markIndex);
                return true;
            } else {
                return false;
            }
        } else {
            throw new IllegalArgumentException("MarkIndex is not in range");
        }

    }

    @Override
    public boolean isClosed() {
        // ROWS WIN FOR CIRCLE AND CROSS
        /*
         * for (int i = 0; i < 9; i = i + 3) {
         * if (this.marks[i].getSymbol() == Symbol.CIRCLE && this.marks[i +
         * 1].getSymbol() == Symbol.CIRCLE
         * && this.marks[i + 2].getSymbol() == Symbol.CIRCLE) {
         * return true;
         * }
         * 
         * if (this.marks[i].getSymbol() == Symbol.CROSS && this.marks[i +
         * 1].getSymbol() == Symbol.CROSS
         * && this.marks[i + 2].getSymbol() == Symbol.CROSS) {
         * return true;
         * }
         * 
         * }
         * 
         * for (int i = 0; i < 3; i++) {
         * if (this.marks[i].getSymbol() == Symbol.CIRCLE && this.marks[i +
         * 3].getSymbol() == Symbol.CIRCLE
         * && this.marks[i + 6].getSymbol() == Symbol.CIRCLE) {
         * return true;
         * }
         * 
         * if (this.marks[i].getSymbol() == Symbol.CROSS && this.marks[i +
         * 3].getSymbol() == Symbol.CROSS
         * && this.marks[i + 6].getSymbol() == Symbol.CROSS) {
         * return true;
         * }
         * 
         * }
         */

        /*
         * throw new UnsupportedOperationException("Unimplemented method 'isClosed'");
         */

        if ((RowsWinCircle() || RowsWinCross() || ColsWinCircle() || ColsWinCross()) == true) {
            return true;// rows/columns have been won
        }
        if (isBoardEmpty() == true) {
            return false; // two cases are covered here, first board is fully empty, board has any empty
                          // mark
        } else {
            return true;// board is completely not empty
        }

    }

    @Override
    public boolean isMovePossible(int markIndex) throws IllegalArgumentException {
        if (markIndex < 9 && markIndex >= 0) {
            if (this.marks[markIndex].getSymbol() == Symbol.EMPTY) {
                return true;
            } else {
                return false;
            }
        } else {
            throw new IllegalArgumentException("MarkIndex is not in range");
        }
    }

    @Override
    public Symbol getWinner() {

        if ((RowsWinCircle() || ColsWinCircle()) == true) {
            return Symbol.CIRCLE;// rows/columns have been won
        }
        if ((RowsWinCross() || ColsWinCross()) == true) {
            return Symbol.CROSS;// rows/columns have been won
        }

        if (isBoardEmpty() == true) {
            return Symbol.EMPTY; // two cases are covered here, first board is fully empty, board has any empty
            // mark
        } else {
            return Symbol.EMPTY;// board is full
        }

    }

}
