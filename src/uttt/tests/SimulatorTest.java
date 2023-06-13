package uttt.tests;

import org.junit.Before;

import org.junit.Test;

import static org.junit.Assert.*;
import static org.junit.Assert.assertArrayEquals;

import static org.junit.Assert.assertEquals;

import static org.junit.Assert.assertFalse;

import static org.junit.Assert.assertThrows;

import static org.junit.Assert.assertTrue;

import uttt.game.BoardInterface;
import uttt.UTTTFactory;
import uttt.game.MarkInterface;
import uttt.utils.Symbol;
import uttt.game.SimulatorInterface;

public class SimulatorTest {

    SimulatorInterface simulator;

    @Before
    public void setUp() throws Exception {
        simulator = UTTTFactory.createSimulator();

    }

    @Test
    public void simplesimTest() {
        assertNotNull(simulator);
    }

    @Test
    public void getBoardstestLengthAndNonNullBoards() {
        // Boards are created, we check length and also if any board is null

        // we then check length too
        BoardInterface[] boards = simulator.getBoards();
        // Check if array of boards lentgh is 9
        assertEquals("Wrong length of array marks", 9, boards.length);

        // check if boards in boards array are not null
        for (BoardInterface boardsinside : boards) {
            assertNotNull(boardsinside);

        }

    }

    // returned array is not null+nonullboards
    @Test
    public void returnedarraynonullandboardstoogetBoards() {
        // Get board array from the simulator
        BoardInterface[] boardsnonull = simulator.getBoards();

        // Assertm board array is not null
        assertNotNull(boardsnonull);

        // Assert no null boards in array
        for (BoardInterface chkboard : boardsnonull) {
            assertNotNull(chkboard);
        }
    }

    /////////////////////////// -SETBOARDS TEST-------////////////////////////////

    @Test
    public void testSetBoardsSuccessfully() {
        BoardInterface[] expectedBoards = new BoardInterface[9]; // an array of expected boards
        // Set the expected boards

        expectedBoards[0] = UTTTFactory.createBoard();
        expectedBoards[1] = UTTTFactory.createBoard();
        expectedBoards[2] = UTTTFactory.createBoard();
        expectedBoards[3] = UTTTFactory.createBoard();
        expectedBoards[4] = UTTTFactory.createBoard();
        expectedBoards[5] = UTTTFactory.createBoard();
        expectedBoards[6] = UTTTFactory.createBoard();
        expectedBoards[7] = UTTTFactory.createBoard();
        expectedBoards[8] = UTTTFactory.createBoard();
        simulator.setBoards(expectedBoards);

        BoardInterface[] actualBoards = simulator.getBoards();// get boards that were set
        // assertEquals("Wrong length of board marks", 9, actualBoards.length);// check
        // length
        // Assert if both arrays of boards match each other
        /*
         * for (BoardInterface chkboard : actualBoards) {
         * assertNotNull(chkboard);
         * }
         */
        assertNotNull(actualBoards[0]);
        assertArrayEquals(expectedBoards, actualBoards);
        for (BoardInterface chkboard : actualBoards) {
            assertNotNull(chkboard);
        }
    }

    @Test
    public void nullelements_setBoards_Exception() {
        // create sim
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        // boards array with some null boards
        BoardInterface[] exboards = new BoardInterface[9];
        exboards[0] = UTTTFactory.createBoard();
        exboards[1] = UTTTFactory.createBoard();
        exboards[2] = null;
        exboards[3] = UTTTFactory.createBoard();
        exboards[4] = null;
        exboards[5] = UTTTFactory.createBoard();
        exboards[6] = UTTTFactory.createBoard();
        exboards[7] = UTTTFactory.createBoard();
        exboards[8] = UTTTFactory.createBoard();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setBoards(exboards);
        });
    }

    @Test // null as boards and exception case is there
    public void NullInput_setBoards_Exception() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        BoardInterface[] boards = null;

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setBoards(boards);
        });
    }

    @Test // More than 9 boards array is exception too

    public void InvalidInput_setBoards_Exception() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        BoardInterface[] falseBoards = new BoardInterface[10];

        // Pass the invalid boards array and ensure an exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setBoards(falseBoards);
        });
    }

    ////////////////////// --GETCURRENTPLAYERSYMBOL

    @Test
    public void getCurrentPlayerSymbolinitialmove() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        simulator.setMarkAt(Symbol.CIRCLE, 0, 0);
        Symbol firstmove = simulator.getCurrentPlayerSymbol();
        assertEquals(Symbol.CIRCLE, firstmove);
    }

    @Test
    public void getCurrentPlayerAfterSet() {// use set symbol to set first then getfirst
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);

        Symbol setSymbol = simulator.getCurrentPlayerSymbol();

        // set the current players symbol, then check if getsymbol gives the correct
        // symbol

        assertEquals(Symbol.CIRCLE, setSymbol);
    }

    //////////// -----------------------------SET PLAYER
    //////////// SYMBOL--------------------------------------------/////////////////////////////////////////

    // set current player symbol
    // set symbol to cross
    // get symbol cross
    // assert true
    @Test
    public void setCurrentPlayerSymbolvalid() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Set the current player symbol to "X" (cross)
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        Symbol getsetsymbol = simulator.getCurrentPlayerSymbol();

        // Assert that the current player symbol is "X" (cross)
        assertEquals(Symbol.CROSS, getsetsymbol);
    }

    // NULL symbol cannot be set for player
    @Test
    public void setCurrentPlayerSymbolexception() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setCurrentPlayerSymbol(null);

        });
    }

    //////////// -----------------------------SET MARK AT---///

    @Test // CASE 1, we set two marks on one board, diff places
    public void setMarkAtValid1() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Set the current player symbol
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        // Symbol currentsymbol = simulator.getCurrentPlayerSymbol();

        boolean result = simulator.setMarkAt(Symbol.CROSS, 0, 3);

        // Assert that the mark is correctly added and the method returns true
        assertTrue("The mark was not correctly added.", result);
    }

    @Test
    public void setMarkAtValid2() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Set the current player symbol
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        // Symbol currentsymbol = simulator.getCurrentPlayerSymbol();

        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        boolean result = simulator.setMarkAt(Symbol.CIRCLE, 0, 3);

        assertEquals("The mark was not correctly added.", Symbol.CIRCLE,
                simulator.getBoards()[0].getMarks()[3].getSymbol());

        // Assert that the mark is correctly added and the method returns true
        assertTrue("The mark was not correctly added.", result);

    }

    /*
     * public void setMarkAtValid2and2() {
     * // Create a new board
     * SimulatorInterface simulator = UTTTFactory.createSimulator();
     * 
     * // Set the current player symbol
     * simulator.setCurrentPlayerSymbol(Symbol.CROSS);
     * //Symbol currentsymbol = simulator.getCurrentPlayerSymbol();
     * 
     * simulator.setMarkAt(Symbol.CROSS, 0, 3);
     * simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
     * boolean result=simulator.setMarkAt(Symbol.CROSS, 0, 3);
     * 
     * 
     * // Assert that the mark is correctly added and the method returns true
     * assertFalse("The mark was not correctly added.", result);
     * }
     */

    @Test
    public void setMarkAtValid3() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Set the current player symbol
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        // Symbol currentsymbol = simulator.getCurrentPlayerSymbol();
        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);

        simulator.setMarkAt(Symbol.CIRCLE, 0, 3);
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        boolean result = simulator.setMarkAt(Symbol.CROSS, 3, 0);

        assertEquals("The mark was not correctly added.", Symbol.CROSS,
                simulator.getBoards()[3].getMarks()[0].getSymbol());
        // Assert that the mark is correctly added and the method returns true
        assertTrue("The mark was not correctly added.", result);

    }

    // INVALID CASE
    @Test
    public void setMarkAtInvalidCase1() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        // Set a mark at 0/6
        simulator.setMarkAt(Symbol.CIRCLE, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);

        boolean result = simulator.setMarkAt(Symbol.CROSS, 0, 0);

        assertFalse("The mark can't be adddes to occupied field.", result);
    }

    @Test
    public void setMarkAtInvalidCase2() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        // Set a mark at 0/6
        simulator.setMarkAt(Symbol.CIRCLE, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);

        simulator.setMarkAt(Symbol.CROSS, 0, 3);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);

        boolean result = simulator.setMarkAt(Symbol.CIRCLE, 4, 3);

        assertFalse("The mark can't be adddes to occupied field.", result);
    }

    @Test
    public void setMarkAtInvalidNULL() {// null case
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setMarkAt(null, 4, 0);
        });

    }

    @Test // -ve board|+ve mark
    public void setMarkAtNegBoard() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // IllegalArgumentException is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setMarkAt(Symbol.CIRCLE, -1, 2);
        });
    }

    @Test // +ve board over bound|+ve mark
    public void setMarkAtPosBoard() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // IllegalArgumentException is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setMarkAt(Symbol.CIRCLE, 10, 2);
        });
    }

    @Test // +ve board|-ve mark
    public void setMarkAtNegMark() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // IllegalArgumentException is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setMarkAt(Symbol.CIRCLE, 2, -2);
        });
    }

    @Test // +ve board|+ve mark over bound
    public void setMarkAtPosMark() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // IllegalArgumentException is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setMarkAt(Symbol.CIRCLE, 3, 10);
        });
    }

    //////// GET NEXT BOARD NO RESTRICTION FIRST
    @Test
    public void testGetIndexNextBoardUnrestricted() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        int expectedIndex = -1; // no restriction for the next move

        int actualIndex = simulator.getIndexNextBoard();

        assertEquals(expectedIndex, actualIndex);
    }

    // VALID CASE
    @Test
    public void getIndexNextBoardValid() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Set the index of next board
        int nextBIndex = 4;
        simulator.setIndexNextBoard(nextBIndex);

        // to get what we set before
        int getIndex = simulator.getIndexNextBoard();

        // Assert that the nextindex is same as getindex
        assertEquals(nextBIndex, getIndex);
    }

    /////////////////// SET NEXT BOARD----------///
    @Test // valid set board
    public void testSetIndexNextBoardValid() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        int index = 6; // valid board index

        simulator.setIndexNextBoard(index);

        int actualIndex = simulator.getIndexNextBoard();
        assertEquals(index, actualIndex);
    }

    @Test
    public void testSetIndexNextBoardNoFixedBoardNext() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        int index = -1; // Assuming -1 represents no fixed next board

        simulator.setIndexNextBoard(index);

        int actualIndex = simulator.getIndexNextBoard();
        assertEquals(-1, actualIndex);
    }

    @Test // positive invalid index
    public void setIndexNextBoardtExceptionPosIndex() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setIndexNextBoard(11);
        });
    }

    @Test // -ve invalid index
    public void setIndexNextBoardtExceptionNegIndex() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setIndexNextBoard(-2);
        });
    }

    /// GAME OVER TESTS
    @Test // each board, rows are won
    public void isGameOverPlayerWinsRow() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();
        BoardInterface[] nineBoards = new BoardInterface[9];// nine boards

        for (int b = 0; b <= 2; b++) {
            BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
            MarkInterface[] marky = new MarkInterface[9];
            marky[0] = UTTTFactory.createMark(Symbol.CROSS, 0);
            marky[1] = UTTTFactory.createMark(Symbol.CROSS, 1);
            marky[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
            marky[3] = UTTTFactory.createMark(Symbol.EMPTY, 3);
            marky[4] = UTTTFactory.createMark(Symbol.EMPTY, 4);
            marky[5] = UTTTFactory.createMark(Symbol.EMPTY, 5);
            marky[6] = UTTTFactory.createMark(Symbol.EMPTY, 6);
            marky[7] = UTTTFactory.createMark(Symbol.EMPTY, 7);
            marky[8] = UTTTFactory.createMark(Symbol.EMPTY, 8);
            firstBoard.setMarks(marky);
            nineBoards[b] = firstBoard;

        }
        nineBoards[3] = UTTTFactory.createBoard();
        nineBoards[4] = UTTTFactory.createBoard();
        nineBoards[5] = UTTTFactory.createBoard();
        nineBoards[6] = UTTTFactory.createBoard();
        nineBoards[7] = UTTTFactory.createBoard();
        nineBoards[8] = UTTTFactory.createBoard();

        simulator.setBoards(nineBoards);

        boolean reswinrow = simulator.isGameOver();
        // Assert that the game is not over
        assertTrue(reswinrow);
    }

    /*
     * @Test // each board, cols are won
     * public void isGameOverPlayerWinsCol() {
     * 
     * SimulatorInterface simulator = UTTTFactory.createSimulator();
     * 
     * // iterate through boards one by one setting marks
     * for (int b = 0; b <= 2; b++) {
     * 
     * // Set marks on the boards
     * simulator.setCurrentPlayerSymbol(Symbol.CROSS);
     * simulator.setMarkAt(Symbol.CROSS, b, 0);
     * simulator.setMarkAt(Symbol.CROSS, b, 3);
     * simulator.setMarkAt(Symbol.CROSS, b, 6);
     * }
     * 
     * boolean reswincol = simulator.isGameOver();
     * // Assert that the game is not over
     * assertTrue(reswincol);
     * }
     */

    public void isGameOverOverTie() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        BoardInterface[] nineBoards = new BoardInterface[9];// nine boards

        for (int b = 0; b <= 8; b++) {
            BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
            MarkInterface[] marky = new MarkInterface[9];
            marky[0] = UTTTFactory.createMark(Symbol.CIRCLE, 0);
            marky[1] = UTTTFactory.createMark(Symbol.CIRCLE, 1);
            marky[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
            marky[3] = UTTTFactory.createMark(Symbol.CROSS, 3);
            marky[4] = UTTTFactory.createMark(Symbol.CROSS, 4);
            marky[5] = UTTTFactory.createMark(Symbol.CIRCLE, 5);
            marky[6] = UTTTFactory.createMark(Symbol.CIRCLE, 6);
            marky[7] = UTTTFactory.createMark(Symbol.CROSS, 7);
            marky[8] = UTTTFactory.createMark(Symbol.CIRCLE, 8);
            firstBoard.setMarks(marky);
            nineBoards[b] = firstBoard;

        }
        simulator.setBoards(nineBoards);

        boolean restie = simulator.isGameOver();
        // Assert that the game is not over
        assertTrue(restie);
    }

    @Test
    public void isGameOverNotOver() {// daily error on wrong symbol so now new marks
        // Create a new simulator
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        BoardInterface[] nineBoards = new BoardInterface[9];// nine boards

        for (int b = 0; b <= 8; b++) {
            BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
            MarkInterface[] marky = new MarkInterface[9];
            marky[0] = UTTTFactory.createMark(Symbol.CIRCLE, 0);
            marky[1] = UTTTFactory.createMark(Symbol.CIRCLE, 1);
            marky[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
            marky[3] = UTTTFactory.createMark(Symbol.CROSS, 3);
            marky[4] = UTTTFactory.createMark(Symbol.CROSS, 4);
            marky[5] = UTTTFactory.createMark(Symbol.CIRCLE, 5);
            marky[6] = UTTTFactory.createMark(Symbol.EMPTY, 6);
            marky[7] = UTTTFactory.createMark(Symbol.EMPTY, 7);
            marky[8] = UTTTFactory.createMark(Symbol.EMPTY, 8);
            firstBoard.setMarks(marky);
            nineBoards[b] = firstBoard;

        }
        simulator.setBoards(nineBoards);

        boolean resnot = simulator.isGameOver();
        // Assert that the game is not over
        assertFalse(resnot);
    }

    ///////////////////// ----ISMOVEPOSSIBLE FIRST
    ///////////////////// ONE------///////////////////////////////

    // isMovePossible the first one
    @Test
    public void isMovePossibleValid() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        simulator.setMarkAt(Symbol.CIRCLE, 0, 4);

        // board has empty cells
        boolean resval = simulator.isMovePossible(4);

        // move is possible
        assertTrue(resval);
    }

    @Test
    public void isMovePossibleValid2() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);

        // board has empty cells
        boolean resval2 = simulator.isMovePossible(0);

        // move is possible
        assertTrue(resval2);
    }

    public void isMovePossibleInValid() {// false case
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        simulator.setMarkAt(Symbol.CIRCLE, 0, 4);

        // board has empty cells
        boolean resval = simulator.isMovePossible(0);

        // move is possible
        assertFalse(resval);
    }

    @Test
    public void isMovePossibleInValid2() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);

        // board has empty cells
        boolean resval2 = simulator.isMovePossible(2);

        // move is possible
        assertFalse(resval2);
    }

    @Test // SURE OF THIS THI IS A NOTE TO CHANGE INCASE ONE FAILS
    public void isMovePossibleInvalidExceptionPos() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.isMovePossible(10);

        });
    }

    @Test /// THIS ONE IS NOT GOING TO FAIL MOSTLY
    public void isMovePossibleEmptyBoard() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // no marks set, empty boards so board move to 0 should be true
        boolean result = simulator.isMovePossible(0);

        // Assert that a move is possible
        assertTrue(result);
    }

    @Test // SURE OF THIS
    public void isMovePossibleInvalidExceptionNeg() {

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.isMovePossible(-10);

        });
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////////
    //////////////////////////////////////////////////////////////////////////////////////////////////////////
    //////////////////////////////////////////////////////////////////////////////////////////////////////////

    /////////////////////////////// SECOND IS MOVE POSSIBLE WHICH WORKS WTIH BOTH
    /////////////////////////////// BOARD AND MARK INDEX//////////

    // is move possible second function
    @Test
    public void isMovePossibleEmpBord() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Test empty board
        boolean result = simulator.isMovePossible(0, 6);

        // needs to be true since empty board
        assertTrue(result);
    }

    @Test
    public void IsMovePossibleSecondValid() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        simulator.setMarkAt(Symbol.CIRCLE, 0, 3);
        // Test a valid board with available empty cells
        boolean result = simulator.isMovePossible(3, 3);

        // Assert move is possible, true
        assertTrue(result);
    }

    @Test
    public void IsMovePossibleSecondValid2() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();
        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        /*
         * simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
         * simulator.setMarkAt(Symbol.CIRCLE, 0, 3);
         */
        // Test a valid board with available empty cells
        boolean result = simulator.isMovePossible(0, 3);

        // Assert move is possible, true
        assertTrue(result);
    }

    // HINWEISS:ACHTUNG:ATTENTION, SOME COMMENT ARE WRONG, since valid cases aere
    // reused for invalid
    //////////////////// PAY ATTENTION TO FALSE
    // COMMENTS-------------------/////////////////////////
    @Test
    public void IsMovePossibleSecondInValid() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
        simulator.setMarkAt(Symbol.CIRCLE, 0, 3);

        // case where you can't choose this board since indexes don't match
        boolean result = simulator.isMovePossible(4, 3);

        // Assert move is false, false
        assertFalse(result);
    }

    @Test
    public void IsMovePossibleSecondInValid2() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        simulator.setCurrentPlayerSymbol(Symbol.CROSS);
        simulator.setMarkAt(Symbol.CROSS, 0, 0);
        /*
         * simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);
         * simulator.setMarkAt(Symbol.CROSS, 0, 3);
         */
        // case where you can't choose this board since indexes don't match
        boolean result = simulator.isMovePossible(4, 3);

        // Assert move is false, false
        assertFalse(result);
    }

    @Test
    public void IsMovePossiblePosBoardOutofBoundsException() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.isMovePossible(10, 5);

        });
    }

    @Test
    public void isMovePossibleExceptionPosMark() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.isMovePossible(1, 10);

        });
    }

    @Test
    public void isMovePossibleExceptionNegBOard() {
        // Create a new simulator
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.isMovePossible(-5, 10);

        });
    }

    @Test
    public void isMovePossibleExceptionMarkNeg() {
        // Create a new simulator
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.isMovePossible(1, -5);

        });
    }

    /////////////////// -----------------------GETWINNER-------/////////////////////////////
    /// NEW CONCEPT used, before i was using setmarkat, it doesn't work, has current
    /////////////////// player symbol problems
    //// I hope to avoid that by directly setting marks without using
    /////////////////// setmartat(symbol,b,m);
    @Test
    public void getWinner_noWinner_continue() {// empty boards, play on
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        Symbol winner = simulator.getWinner();

        assertEquals(Symbol.EMPTY, winner);
    }

    ///////////////////// JUST FOUND OUT THIS IS
    ///////////////////// USELESS-------LOL-----LOL--------LOL----------------
    /*
     * @Test
     * public void getWinnerColWin() {// columon win in the first board
     * SimulatorInterface simulator = UTTTFactory.createSimulator();
     * 
     * BoardInterface[] nineBoards = new BoardInterface[9];// nine boards
     * BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
     * // the marks for the first board
     * MarkInterface[] marky = new MarkInterface[9];
     * marky[0] = UTTTFactory.createMark(Symbol.CROSS, 0);
     * marky[1] = UTTTFactory.createMark(Symbol.CROSS, 1);
     * marky[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
     * marky[3] = UTTTFactory.createMark(Symbol.EMPTY, 3);
     * marky[4] = UTTTFactory.createMark(Symbol.EMPTY, 4);
     * marky[5] = UTTTFactory.createMark(Symbol.EMPTY, 5);
     * marky[6] = UTTTFactory.createMark(Symbol.EMPTY, 6);
     * marky[7] = UTTTFactory.createMark(Symbol.EMPTY, 7);
     * marky[8] = UTTTFactory.createMark(Symbol.EMPTY, 8);
     * 
     * // the first board and set its marks
     * 
     * firstBoard.setMarks(marky);
     * 
     * // first board to the expectedBoards array
     * nineBoards[0] = firstBoard;
     * 
     * // expected boards to the simulator
     * simulator.setBoards(nineBoards);
     * 
     * Symbol winner = simulator.getWinner();
     * 
     * assertEquals(Symbol.CROSS, winner);
     * }
     */

    ///////////////////// JUST FOUND OUT THIS IS
    ///////////////////// USELESS-------LOL-----LOL--------LOL----------------

    /*
     * @Test
     * public void getWinnerRowWin() {// win across one board on the row
     * SimulatorInterface simulator = UTTTFactory.createSimulator();
     * 
     * BoardInterface[] nineBoards = new BoardInterface[9];// nine boards
     * 
     * BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
     * // the marks for the first board
     * MarkInterface[] marky = new MarkInterface[9];
     * marky[0] = UTTTFactory.createMark(Symbol.CIRCLE, 0);
     * marky[1] = UTTTFactory.createMark(Symbol.CIRCLE, 1);
     * marky[2] = UTTTFactory.createMark(Symbol.CIRCLE, 2);
     * marky[3] = UTTTFactory.createMark(Symbol.EMPTY, 3);
     * marky[4] = UTTTFactory.createMark(Symbol.EMPTY, 4);
     * marky[5] = UTTTFactory.createMark(Symbol.EMPTY, 5);
     * marky[6] = UTTTFactory.createMark(Symbol.EMPTY, 6);
     * marky[7] = UTTTFactory.createMark(Symbol.EMPTY, 7);
     * marky[8] = UTTTFactory.createMark(Symbol.EMPTY, 8);
     * 
     * // the first board and set its marks
     * 
     * firstBoard.setMarks(marky);
     * 
     * // first board to the expectedBoards array
     * nineBoards[0] = firstBoard;
     * 
     * // expected boards to the simulator
     * simulator.setBoards(nineBoards);
     * 
     * Symbol winner = simulator.getWinner();
     * 
     * assertEquals(Symbol.CIRCLE, winner);
     * }
     */

    @Test /// CHANGE IMPLENTED FOR DAILY, failed because of null mark, mark has to be
          /// fixed
    public void getWinnerPlayerWinsUTTT() {// three boards won and UTTT achieved

        SimulatorInterface simulator = UTTTFactory.createSimulator();
        BoardInterface[] nineBoards = new BoardInterface[9];// nine boards

        for (int b = 0; b <= 2; b++) {
            BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
            MarkInterface[] marky = new MarkInterface[9];
            marky[0] = UTTTFactory.createMark(Symbol.CROSS, 0);
            marky[1] = UTTTFactory.createMark(Symbol.CROSS, 1);
            marky[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
            marky[3] = UTTTFactory.createMark(Symbol.EMPTY, 3);
            marky[4] = UTTTFactory.createMark(Symbol.EMPTY, 4);
            marky[5] = UTTTFactory.createMark(Symbol.EMPTY, 5);
            marky[6] = UTTTFactory.createMark(Symbol.EMPTY, 6);
            marky[7] = UTTTFactory.createMark(Symbol.EMPTY, 7);
            marky[8] = UTTTFactory.createMark(Symbol.EMPTY, 8);
            firstBoard.setMarks(marky);
            nineBoards[b] = firstBoard;

        }
        nineBoards[3] = UTTTFactory.createBoard();
        nineBoards[4] = UTTTFactory.createBoard();
        nineBoards[5] = UTTTFactory.createBoard();
        nineBoards[6] = UTTTFactory.createBoard();
        nineBoards[7] = UTTTFactory.createBoard();
        nineBoards[8] = UTTTFactory.createBoard();

        simulator.setBoards(nineBoards);

        Symbol result = simulator.getWinner();

        assertEquals(Symbol.CROSS, result);
    }

    @Test // CHANGE IMPLEMENTED FOR DAILY(boards were set to null)
    public void getWinnerNoWinnerYet() {
        // SET ONE BOARD, DO NOT USE
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        BoardInterface[] nineBoards = new BoardInterface[9];// nine boards

        BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
        // the marks for the first board
        MarkInterface[] marky = new MarkInterface[9];
        marky[0] = UTTTFactory.createMark(Symbol.CIRCLE, 0);
        marky[1] = UTTTFactory.createMark(Symbol.CIRCLE, 1);
        marky[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
        marky[3] = UTTTFactory.createMark(Symbol.CROSS, 3);
        marky[4] = UTTTFactory.createMark(Symbol.CROSS, 4);
        marky[5] = UTTTFactory.createMark(Symbol.CIRCLE, 5);
        marky[6] = UTTTFactory.createMark(Symbol.CIRCLE, 6);
        marky[7] = UTTTFactory.createMark(Symbol.CROSS, 7);
        marky[8] = UTTTFactory.createMark(Symbol.CIRCLE, 8);

        // the first board and set its marks

        firstBoard.setMarks(marky);

        // Assign the first board to the expectedBoards array
        nineBoards[0] = firstBoard;

        nineBoards[1] = UTTTFactory.createBoard();
        nineBoards[2] = UTTTFactory.createBoard();
        nineBoards[3] = UTTTFactory.createBoard();
        nineBoards[4] = UTTTFactory.createBoard();
        nineBoards[5] = UTTTFactory.createBoard();
        nineBoards[6] = UTTTFactory.createBoard();
        nineBoards[7] = UTTTFactory.createBoard();
        nineBoards[8] = UTTTFactory.createBoard();

        // Assign the expected boards to the simulator
        simulator.setBoards(nineBoards);

        Symbol result = simulator.getWinner();

        // the result is Symbol.EMPTY
        assertEquals(Symbol.EMPTY, result);
    }

    @Test /// DAILY TEST SHOWS IT WORKS PERFECTLY
    public void getWinnerNoWinner() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        BoardInterface[] nineBoards = new BoardInterface[9];// nine boards

        for (int b = 0; b <= 8; b++) {
            BoardInterface firstBoard = UTTTFactory.createBoard();// one board created
            MarkInterface[] marky = new MarkInterface[9];
            marky[0] = UTTTFactory.createMark(Symbol.CIRCLE, 0);
            marky[1] = UTTTFactory.createMark(Symbol.CIRCLE, 1);
            marky[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
            marky[3] = UTTTFactory.createMark(Symbol.CROSS, 3);
            marky[4] = UTTTFactory.createMark(Symbol.CROSS, 4);
            marky[5] = UTTTFactory.createMark(Symbol.CIRCLE, 5);
            marky[6] = UTTTFactory.createMark(Symbol.CIRCLE, 6);
            marky[7] = UTTTFactory.createMark(Symbol.CROSS, 7);
            marky[8] = UTTTFactory.createMark(Symbol.CIRCLE, 8);
            firstBoard.setMarks(marky);
            nineBoards[b] = firstBoard;

        }
        simulator.setBoards(nineBoards);

        Symbol result = simulator.getWinner();

        // the result is Symbol.EMPTY
        assertEquals(Symbol.EMPTY, result);
    }

    //////////////// --REMINDER DAILY TEST SIM
    //////////////// REPLACEMENT-----/////////////////////////////////////

}
