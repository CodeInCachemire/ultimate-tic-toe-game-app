package uttt.tests;

import static org.junit.Assert.*;
import static org.junit.Assert.assertArrayEquals;

import static org.junit.Assert.assertEquals;

import static org.junit.Assert.assertFalse;

import static org.junit.Assert.assertThrows;

import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import uttt.game.SimulatorInterface;
import uttt.game.BoardInterface;
import uttt.UTTTFactory;
import uttt.game.MarkInterface;
import uttt.utils.Symbol;

public class BoardTest {

    SimulatorInterface simulator;

    @Before
    public void setUp() throws Exception {
        simulator = UTTTFactory.createSimulator();

    }

    @Test
    public void simpleSetPieceTest() {
        assertNotNull(simulator);
    }

    /*
     * BoardInterface board;
     * 
     * 
     * @Before
     * public void setUp() throws Exception
     * {
     * board = UTTTFactory.createBoard();
     * }
     */

    // So first we see whether the get marks works properly, this is almost two
    // tests in one
    // First the length is controlled, has to be 9
    // Second what is also controlled is that there exists empty elements in this
    // newlycreated board
    @Test
    public void getMarkstestemptyboard() {

        // Board is implemented and created
        BoardInterface board = UTTTFactory.createBoard();
        // we get the marks from board to marks object
        // we then check length too

        MarkInterface[] marks = board.getMarks();
        assertEquals("Wrong length of array marks", 9, marks.length);
        for (MarkInterface currentmark : marks) {
            assertEquals(Symbol.EMPTY, currentmark.getSymbol());
        }
    }

    @Test
    public void testSetMarks_ValidArray() {
        BoardInterface board = UTTTFactory.createBoard();

        MarkInterface[] setmarksvalid = new MarkInterface[9];
        // Populate the marks array with valid marks
        for (int i = 0; i < setmarksvalid.length; i++) {
            setmarksvalid[i] = UTTTFactory.createMark(Symbol.CROSS, i);
        }

        // Set the marks on the board
        board.setMarks(setmarksvalid);

        // Get the marks from the board
        MarkInterface[] retrievedmarks1 = board.getMarks();
        assertEquals("Wrong length of array marks", 9, retrievedmarks1.length);
        // Assert that the retrieved marks are the same as the ones set
        for (MarkInterface currentmarksss : retrievedmarks1) {
            assertEquals(Symbol.CROSS, currentmarksss.getSymbol());
        }
    }

    @Test
    public void setMarks_AlreadyOccupiedBoard_ThrowsIllegalArgumentException() {
        BoardInterface board = UTTTFactory.createBoard();

        // Set all marks on the board
        MarkInterface[] Marks = new MarkInterface[9];
        Marks[0] = UTTTFactory.createMark(Symbol.CIRCLE, 0);
        Marks[1] = UTTTFactory.createMark(Symbol.CROSS, 1);
        Marks[2] = UTTTFactory.createMark(Symbol.CIRCLE, 2);
        Marks[3] = UTTTFactory.createMark(Symbol.CROSS, 3);
        Marks[4] = UTTTFactory.createMark(Symbol.CIRCLE, 4);
        Marks[5] = UTTTFactory.createMark(Symbol.CROSS, 5);
        Marks[6] = UTTTFactory.createMark(Symbol.CIRCLE, 6);
        Marks[7] = UTTTFactory.createMark(Symbol.CROSS, 7);
        Marks[8] = UTTTFactory.createMark(Symbol.CIRCLE, 8);
        board.setMarks(Marks);

        // Verify that an this cannot be done
        assertFalse(board.setMarkAt(Symbol.CIRCLE, 5));

    }

    /*
     * @Test
     * public void testSetMarks_EmptyArray() {
     * BoardInterface board = UTTTFactory.createBoard();
     * 
     * MarkInterface[] setmarksemp = new MarkInterface[9];
     * 
     * // Set the empty marks array on the board
     * board.setMarks(setmarksemp);
     * 
     * // Get the marks from the board
     * MarkInterface[] retrievedMarks2 = board.getMarks();
     * 
     * // Assert that all marks in the retrieved array are Symbol.EMPTY
     * for (MarkInterface currentmark2 : retrievedMarks2) {
     * assertEquals(Symbol.EMPTY, currentmark2.getSymbol());
     * }
     * }
     */

    // TWO CASES FOR SET MARK AT
    // CASE 1:It is an empty place and mark can be set
    @Test
    public void testSetMarkAtValid() {
        BoardInterface board = UTTTFactory.createBoard();

        // Set a mark on the board at a valid position
        boolean result = board.setMarkAt(Symbol.CROSS, 0);

        // Ensure mark was correctly put
        assertTrue(result);

        /*
         * // Retrieve marks on Board
         * MarkInterface[] marks = board.getMarks();
         * 
         * // Ensure that the mark has the correct symbol
         * assertEquals(Symbol.CROSS, marks[0].getSymbol());
         */
    }

    // CASE 2: MARK CANNOT BE SET(includes case for)
    @Test
    public void testSetMarkAtInValid() {
        BoardInterface board = UTTTFactory.createBoard();
        Symbol oldsymbol = Symbol.CROSS;
        // Set a mark on the board at a valid move position
        board.setMarkAt(oldsymbol, 4);

        Symbol newsymbol = Symbol.CIRCLE;
        int i = 4;

        // TRY setting second mark
        boolean result = board.setMarkAt(newsymbol, i);

        // Ensure that the mark was not added and result is false
        assertFalse("Mark set on preoccupied field", result);
        /*
         * // Retrieve the marks on the board
         * MarkInterface[] setmarkat = board.getMarks();
         * 
         * // Ensure that the mark at the specified position has the correct symbol
         * assertEquals(Symbol.CROSS, setmarkat[0].getSymbol());
         */
    }

    // EXCEPTION CASE is when the invalid position is given
    @Test
    public void testSetMarkAtNegativeIndex() {
        // Set a mark on the board at-invalid mark index
        Symbol dasymbol = Symbol.CIRCLE;
        int markIndex = -1;
        BoardInterface board = UTTTFactory.createBoard();
        assertThrows(IllegalArgumentException.class, () -> {
            board.setMarkAt(dasymbol, markIndex);
        });// For example, mark index is out of bounds(-ve case)
    }

    @Test
    public void testSetMarkAtInvalidIndex() {
        // Set a mark on the board at-invalid mark index
        Symbol dasymbol = Symbol.CIRCLE;
        int markIndex = 9;
        BoardInterface board = UTTTFactory.createBoard();
        assertThrows(IllegalArgumentException.class, () -> {
            board.setMarkAt(dasymbol, markIndex);
        });// For example, mark index is out of bounds(+ve case)
    }

    ////////////// ---ISCLOSED------ ///////

    // isclosed for empty board is false
    @Test
    public void testisClosedempty() {
        BoardInterface board = UTTTFactory.createBoard();
        boolean result = board.isClosed();
        assertFalse("Board is empty", result);

    }

    // isclosed for win case, someone won, true
    @Test
    public void testisClosedWinTrue() {
        BoardInterface board = UTTTFactory.createBoard();
        board.setMarkAt(Symbol.CROSS, 0);
        board.setMarkAt(Symbol.CROSS, 1);
        board.setMarkAt(Symbol.CROSS, 2);
        boolean result = board.isClosed();
        assertTrue("Board is won", result);

    }

    // boardhas space to play ahead, false from isclosed
    @Test
    public void testisClosedopen() {
        BoardInterface board = UTTTFactory.createBoard();
        /*
         * board.setMarkAt(Symbol.CROSS, 0);
         * board.setMarkAt(Symbol.CROSS, 1);
         * board.setMarkAt(Symbol.EMPTY, 2);
         * board.setMarkAt(Symbol.CROSS, 3);
         * board.setMarkAt(Symbol.EMPTY, 4);
         * board.setMarkAt(Symbol.CROSS, 5);
         * board.setMarkAt(Symbol.EMPTY, 6);
         */
        board.setMarkAt(Symbol.CIRCLE, 0);
        board.setMarkAt(Symbol.CROSS, 1);
        boolean result = board.isClosed();
        assertFalse("Board is still open", result);

    }

    // board does't have any space left, true is returned
    @Test
    public void testisClosedtie() {
        BoardInterface board = UTTTFactory.createBoard();
        board.setMarkAt(Symbol.CROSS, 0);
        board.setMarkAt(Symbol.CROSS, 1);
        board.setMarkAt(Symbol.CIRCLE, 2);
        board.setMarkAt(Symbol.CIRCLE, 3);
        board.setMarkAt(Symbol.CROSS, 4);
        board.setMarkAt(Symbol.CROSS, 5);
        board.setMarkAt(Symbol.CROSS, 6);
        board.setMarkAt(Symbol.CIRCLE, 7);
        board.setMarkAt(Symbol.CIRCLE, 8);
        boolean result = board.isClosed();
        assertTrue("Board is in tie ", result);

    }

    @Test
    public void MovePossibleTestonEmptyCell() {
        BoardInterface board = UTTTFactory.createBoard();
        // Set empty mark at a valid position

        board.setMarkAt(Symbol.EMPTY, 8);

        // Check if the move at the specified position is possible, which it should be
        boolean result = board.isMovePossible(8);

        // Ensure that the move is possible and the result is true
        assertTrue("Move possible on Empty not working", result);

    }

    @Test
    public void MovePossibleTestInvalid()// replicate above test, change asserttrue to false
    {
        BoardInterface board = UTTTFactory.createBoard();
        // Set a mark at a valid position
        board.setMarkAt(Symbol.CROSS, 3);

        // Check if the move at the specified position is possible
        boolean result = board.isMovePossible(3);

        // Ensure that the move is possible and the result is true
        assertFalse("Move Invalid not working", result);

    }

    // INVALID MARK CELL +ve side

    @Test
    public void testexceptionMoveNotPossibleOutofBounds() {
        // Arrange
        BoardInterface board = UTTTFactory.createBoard();
        // Assert exception
        assertThrows(IllegalArgumentException.class, () -> {
            board.isMovePossible(9);
        });

    }

    @Test
    public void testMovePossiblenegativemove() {
        // Arrange
        BoardInterface board = UTTTFactory.createBoard();
        // Assert exception
        assertThrows(IllegalArgumentException.class, () -> {
            board.isMovePossible(-1);
        });

    }

    @Test
    public void getWinnerTestEmpty() {// Empty Board
        BoardInterface board = UTTTFactory.createBoard();

        Symbol finalsymbol = board.getWinner();

        // final symbol should be empty for unfinished board
        assertEquals("Board is empty not passed", Symbol.EMPTY, finalsymbol);

    }

    @Test
    public void getWinnerTestUnfinished() {// Unfinished board
        BoardInterface board = UTTTFactory.createBoard();
        // Set a mark at a valid position
        board.setMarkAt(Symbol.CROSS, 6);

        // symbol to get the finalsymbol
        Symbol finalsymbol = board.getWinner();

        // final symbol should be empty for unfinished board
        assertEquals("Board is unfinished not displaying empty", Symbol.EMPTY, finalsymbol);

    }

    @Test
    public void getWinnerTestWinRow() {
        BoardInterface board = UTTTFactory.createBoard();

        board.setMarkAt(Symbol.CROSS, 0);
        board.setMarkAt(Symbol.CROSS, 1);
        board.setMarkAt(Symbol.CROSS, 2);

        Symbol finalsymbol = board.getWinner();

        // final symbol should be empty for unfinished board
        assertEquals("Get winner implementation", Symbol.CROSS, finalsymbol);

    }

    @Test
    public void getWinnerTest_Tie() {
        // Arrange
        BoardInterface board = UTTTFactory.createBoard();
        board.setMarkAt(Symbol.CROSS, 0);
        board.setMarkAt(Symbol.CIRCLE, 1);
        board.setMarkAt(Symbol.CROSS, 2);
        board.setMarkAt(Symbol.CIRCLE, 3);
        board.setMarkAt(Symbol.CIRCLE, 4);
        board.setMarkAt(Symbol.CROSS, 5);
        board.setMarkAt(Symbol.CIRCLE, 6);
        board.setMarkAt(Symbol.CROSS, 7);
        board.setMarkAt(Symbol.CIRCLE, 8);

        // Act
        Symbol winner = board.getWinner();

        // Assert
        assertEquals("Get winner tie case", Symbol.EMPTY, winner);
    }

    @Test
    public void getWinnerTestWinCol() {
        BoardInterface board = UTTTFactory.createBoard();

        board.setMarkAt(Symbol.CROSS, 0);
        board.setMarkAt(Symbol.CROSS, 3);
        board.setMarkAt(Symbol.CROSS, 6);

        Symbol finalsymbol = board.getWinner();

        // final symbol should be empty for unfinished board
        assertEquals("Get winner implementation for column", Symbol.CROSS, finalsymbol);

    }

    @Test
    public void getWinnerTestWinDiag() {
        BoardInterface board = UTTTFactory.createBoard();

        board.setMarkAt(Symbol.CROSS, 0);
        board.setMarkAt(Symbol.CROSS, 4);
        board.setMarkAt(Symbol.CROSS, 8);

        Symbol finalsymbol = board.getWinner();

        // final symbol should be empty for unfinished board
        assertEquals("Get winner implementation for column", Symbol.CROSS, finalsymbol);

    }

}
