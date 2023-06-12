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
    public void simpleSetPieceTest() {
        assertNotNull(simulator);
    }

    @Test
    public void getMarkstestemptyboard() {
        // Board is implemented and created
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        BoardInterface[] expectedBoards = new BoardInterface[9];

        // we get the marks from board to marks object
        // we then check length too
        BoardInterface[] boards = simulator.getBoards();
        assertEquals("Wrong length of array marks", 9, boards.length);

    }

    @Test
    public void testGetBoards() {
        BoardInterface[] expectedBoards = new BoardInterface[9]; // Create an array of expected boards
        // Set up the expected boards using your implementation
        // For example: expectedBoards[0] = createBoard();

        simulator.setBoards(expectedBoards);
        BoardInterface[] actualBoards = simulator.getBoards();
        assertEquals("Wrong length of board marks", 9, actualBoards.length);
        assertArrayEquals(expectedBoards, actualBoards);

        // assertTrue("Number of boards should be less than or equal to 9",
        // actualBoards.length == 9);
    }

}
