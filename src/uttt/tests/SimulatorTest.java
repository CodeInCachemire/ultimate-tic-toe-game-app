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
        simulator.setBoards(expectedBoards);

        BoardInterface[] actualBoards = simulator.getBoards();// get boards that were set
        assertEquals("Wrong length of board marks", 9, actualBoards.length);// check length
        // Assert if both arrays of boards match each other
        assertArrayEquals(expectedBoards, actualBoards);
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
        // Invalid length or null elements

        // Pass the invalid boards array and ensure an exception is thrown
        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setBoards(falseBoards);
        });
    }

    ////////////////////// --GETCURRENTPLAYERSYMBOL

    @Test
    public void getCurrentPlayerSymbolinitialmove() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // simulator.setMarkAt(Symbol.CIRCLE, 0, 0);
        Symbol firstmove = simulator.getCurrentPlayerSymbol();
        assertEquals(Symbol.CROSS, firstmove);
    }

    @Test
    public void getCurrentPlayerSymbolsecondmove() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        simulator.setMarkAt(Symbol.CROSS, 0, 1);
        Symbol secondmove = simulator.getCurrentPlayerSymbol();
        assertEquals(Symbol.CIRCLE, secondmove);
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

    // EMPTY symbol cannot be set for a player
    @Test
    public void setCurrentPlayerSymbolExceptionEmpty() {

        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertThrows(IllegalArgumentException.class, () -> {
            simulator.setCurrentPlayerSymbol(Symbol.EMPTY);

        });
    }

    //////////// -----------------------------SET MARK AT---///

    @Test
    public void setMarkAtValid() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        // Set the current player symbol
        Symbol csymbol = Symbol.CIRCLE;

        // Set a mark at a valid board position
        int bIndex = 0;
        int mIndex = 3;
        boolean result = simulator.setMarkAt(csymbol, bIndex, mIndex);

        // Assert that the mark is correctly added and the method returns true
        assertTrue("The mark was not correctly added.", result);
    }

    // INVALID CASE
    @Test
    public void setMarkAtInvalidCase() {
        // Create a new board
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        // Set the current player symbol
        Symbol s1 = Symbol.CIRCLE;
        Symbol s2 = Symbol.CROSS;
        // Set a mark at 0/6
        simulator.setMarkAt(s1, 0, 6);

        int bIndex = 0;
        int mIndex = 6;

        boolean result = simulator.setMarkAt(s2, bIndex, mIndex);
        // Assert that the mark is not added and the method returns false
        assertFalse("The mark can't be adddes to occupied field.", result);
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
            simulator.setIndexNextBoard(-1);
        });
    }

    /// GAME OVER TESTS

}
