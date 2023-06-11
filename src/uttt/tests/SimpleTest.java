package uttt.tests;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uttt.UTTTFactory;
import uttt.game.MarkInterface;
import uttt.game.SimulatorInterface;
import uttt.utils.Symbol;
import uttt.game.BoardInterface;

public class SimpleTest {

	SimulatorInterface simulator;

	@Before
	public void setUp() throws Exception {
		simulator = UTTTFactory.createSimulator();

	}

	@Test
	public void simpleSetPieceTest() {
		assertNotNull(simulator);
	}

	// CASE WILL BE REPLICATED THREE times, important chnage here is mark and
	// actualsymbol needs to be declared at top
	// basically first push tested just one case, all three cases need to be tested
	// CONCLUSION FOR GET SYMBOL
	// any arbitrary symbol belong to EMPTY|CROSS|CIRCLE can be chosen

	// GET SYMBOL TEST|IF CROSS IS CHOSEN, set mark, then use get symbol and the
	// symbol we get should be the same as the one we chose
	@Test
	public void getSymbolofMarkTest() {
		Symbol myinputsymbol;
		myinputsymbol = Symbol.CROSS;// reference output which after execution of fucntion comparison will happen
		MarkInterface mark = UTTTFactory.createMark(myinputsymbol, 0); // Create a MarkInterface implementation with
																		// symbol
		// CROSS at position 0
		Symbol actualSymbol = mark.getSymbol();
		assertEquals("Expected symbol CROSS", myinputsymbol, actualSymbol);// THIS LINE CHECKS WHETHER MY FUNC WORKS
	}

	// same concept as getsymboltest
	@Test
	public void getPositionofMarkTest() {
		int position = 6;
		MarkInterface mark = UTTTFactory.createMark(Symbol.CIRCLE, position); // Create a MarkInterface implementation
																				// with symbol CIRCLE at position 5
		int actualPosition = mark.getPosition();
		assertEquals("Expected position 6", position, actualPosition);

	}

	// Requires getsymbol to be correct// A note for self too, that getsymbol needs
	// to wrok for setsymbol to work too
	// Setsymbol's test works using getsymbol to get the symbol we have set. so get
	// symbol needs to get the symbol we set
	// it is then equaled to check truth
	@Test
	public void setSymbolofMarkTest() {
		MarkInterface mark = UTTTFactory.createMark(Symbol.EMPTY, 2);
		// Create a MarkInterface implementation with EMPTY at any position
		mark.setSymbol(Symbol.CROSS); // Set the symbol of the mark to C
		Symbol actualSymbol = mark.getSymbol();
		assertEquals("Expected symbol CROSS", Symbol.CROSS, actualSymbol);

	}

	//// EXEPTION NEeeded
	@Test
	public void testSetSymbolNull() {
		MarkInterface markinvalid = UTTTFactory.createMark(Symbol.CROSS, 1);
		assertThrows(IllegalArgumentException.class, () -> {
			markinvalid.setSymbol(null);
		});
	}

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

	/*
	 * @Test
	 * public void testGetMarks_AfterSetMark()
	 * {
	 * // Arrange
	 * BoardInterface board = UTTTFactory.createBoard();
	 * board.setMarkAt(Symbol.CROSS, 4);
	 * 
	 * // Act
	 * MarkInterface[] marks = board.getMarks();
	 * 
	 * // Assert
	 * MarkInterface[] expectedMarks = new MarkInterface[9];
	 * for (int i = 0; i < 9; i++) {
	 * if (i == 4) {
	 * expectedMarks[i] = UTTTFactory.createMark(Symbol.CROSS, i);
	 * } else {
	 * expectedMarks[i] = UTTTFactory.createMark(Symbol.EMPTY, i);
	 * }
	 * }
	 * 
	 * assertArrayEquals(expectedMarks, marks);
	 * }
	 * 
	 * @Test
	 * public void testforsetMarks() {
	 * // Test the getMarks() method after setting marks on the board
	 * BoardInterface board = UTTTFactory.createBoard();
	 * 
	 * // Set marks on the board at let's say 4 random places
	 * MarkInterface[] marks = new MarkInterface[9];
	 * marks[0] = UTTTFactory.createMark(Symbol.CROSS, 0);
	 * marks[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
	 * marks[3] = UTTTFactory.createMark(Symbol.CIRCLE, 3);
	 * marks[6] = UTTTFactory.createMark(Symbol.CROSS, 6);
	 * board.setMarks(marks);
	 * 
	 * // get marks we have set from the board
	 * MarkInterface[] the_setMarks = board.getMarks();
	 * 
	 * // Ensure the marks we set are the same as the same as the ones we got
	 * assertArrayEquals(marks, the_setMarks);
	 * 
	 * }
	 * 
	 * // EXCEPTION CASE
	 * 
	 * @Test
	 * public void testSetMarks_NullMarks() {
	 * // Arrange
	 * BoardInterface board = UTTTFactory.createBoard();
	 * 
	 * assertThrows(IllegalArgumentException.class, () -> {
	 * board.setMarks(null);
	 * });
	 * 
	 * }
	 * 
	 * // INVALID MARK LENGTH
	 * 
	 * @Test
	 * public void testSetMarks_InvalidMarksLength() {
	 * // Arrange
	 * BoardInterface board = UTTTFactory.createBoard();
	 * MarkInterface[] marks = new MarkInterface[5]; // Invalid length
	 * 
	 * // Assert exception
	 * assertThrows(IllegalArgumentException.class, () -> {
	 * board.setMarks(marks);
	 * });
	 * 
	 * }
	 * 
	 * // TWO CASES FOR SET MARK AT
	 * // CASE 1:It is an empty place and mark can be set
	 * 
	 * @Test
	 * void testSetMarkAtValid() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * 
	 * // Set a mark on the board at a valid position
	 * boolean result = board.setMarkAt(Symbol.CROSS, 0);
	 * 
	 * // Ensure mark was correctly put
	 * assertTrue(result);
	 * 
	 * // Retrieve marks on Board
	 * MarkInterface[] marks = board.getMarks();
	 * 
	 * // Ensure that the mark has the correct symbol
	 * assertEquals(Symbol.CROSS, marks[0].getSymbol());
	 * }
	 * 
	 * // CASE 2: MARK CANNOT BE SET(includes case for)
	 * 
	 * @Test
	 * void testSetMarkAtInValid() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * 
	 * // Set a mark on the board at a valid move position
	 * board.setMarkAt(Symbol.CROSS, 0);
	 * 
	 * // TRY setting second mark
	 * boolean result = board.setMarkAt(Symbol.CIRCLE, 0);
	 * 
	 * // Ensure that the mark was not added and result is false
	 * assertFalse(result);
	 * 
	 * // Retrieve the marks on the board
	 * MarkInterface[] marks = board.getMarks();
	 * 
	 * // Ensure that the mark at the specified position has the correct symbol
	 * assertEquals(Symbol.CROSS, marks[0].getSymbol());
	 * }
	 * 
	 * // EXCEPTION CASE is when the invalid position is given
	 * 
	 * @Test
	 * void testSetMarkAtIllegalPosition() {
	 * // Set a mark on the board at-invalid mark index
	 * 
	 * BoardInterface board = UTTTFactory.createBoard();
	 * assertThrows(IllegalArgumentException.class, () -> {
	 * board.setMarkAt(Symbol.CROSS, -1);
	 * });// For example, mark index is out of bounds
	 * }
	 * 
	 * // isclosed for empty board is false
	 * 
	 * @Test
	 * void testisClosedempty() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * boolean result = board.isClosed();
	 * assertFalse("Board is empty", result);
	 * 
	 * }
	 * 
	 * // isclosed for win case, someone won, true
	 * 
	 * @Test
	 * void testisClosedwin() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * board.setMarkAt(Symbol.CROSS, 0);
	 * board.setMarkAt(Symbol.CROSS, 1);
	 * board.setMarkAt(Symbol.CROSS, 2);
	 * boolean result = board.isClosed();
	 * assertTrue("Board is empty", result);
	 * 
	 * }
	 * 
	 * // boardhas space to play ahead, false from isclosed
	 * 
	 * @Test
	 * void testisClosedopen() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * board.setMarkAt(Symbol.CROSS, 0);
	 * board.setMarkAt(Symbol.CROSS, 3);
	 * board.setMarkAt(Symbol.CROSS, 2);
	 * boolean result = board.isClosed();
	 * assertFalse("Board is empty", result);
	 * 
	 * }
	 * 
	 * // board does't have any space left, true is returned
	 * 
	 * @Test
	 * void testisClosednomoveleft() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * board.setMarkAt(Symbol.CROSS, 0);
	 * board.setMarkAt(Symbol.CROSS, 1);
	 * board.setMarkAt(Symbol.CIRCLE, 2);
	 * board.setMarkAt(Symbol.CIRCLE, 3);
	 * board.setMarkAt(Symbol.CROSS, 4);
	 * board.setMarkAt(Symbol.CROSS, 5);
	 * board.setMarkAt(Symbol.CROSS, 6);
	 * board.setMarkAt(Symbol.CIRCLE, 7);
	 * board.setMarkAt(Symbol.CIRCLE, 8);
	 * boolean result = board.isClosed();
	 * assertTrue("Board is empty", result);
	 * 
	 * }
	 * 
	 * @Test
	 * void MovePossibleTest() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * // Set a mark at a valid position
	 * board.setMarkAt(Symbol.CROSS, 0);
	 * 
	 * // Check if the move at the specified position is possible
	 * boolean result = board.isMovePossible(1);
	 * 
	 * // Ensure that the move is possible and the result is true
	 * assertTrue(result);
	 * 
	 * }
	 * 
	 * @Test
	 * void MovePossibleTestInvalid()// replicate above test, change asserttrue to
	 * false
	 * {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * // Set a mark at a valid position
	 * board.setMarkAt(Symbol.CROSS, 2);
	 * 
	 * // Check if the move at the specified position is possible
	 * boolean result = board.isMovePossible(2);
	 * 
	 * // Ensure that the move is possible and the result is true
	 * assertFalse("Move Invalid not working", result);
	 * 
	 * }
	 * 
	 * // INVALID MARK LENGTH
	 * 
	 * @Test
	 * public void testexceptionMoveNotPossibleOutofBounds() {
	 * // Arrange
	 * BoardInterface board = UTTTFactory.createBoard();
	 * // Assert exception
	 * assertThrows(IllegalArgumentException.class, () -> {
	 * board.isMovePossible(9);
	 * });
	 * 
	 * }
	 * 
	 * @Test
	 * public void testMovePossiblenegativemove() {
	 * // Arrange
	 * BoardInterface board = UTTTFactory.createBoard();
	 * // Assert exception
	 * assertThrows(IllegalArgumentException.class, () -> {
	 * board.isMovePossible(-1);
	 * });
	 * 
	 * }
	 * 
	 * @Test
	 * void getWinnerTestEmpty() {// Empty Board
	 * BoardInterface board = UTTTFactory.createBoard();
	 * 
	 * Symbol finalsymbol = board.getWinner();
	 * 
	 * // final symbol should be empty for unfinished board
	 * assertEquals("Board is empty not passed", Symbol.EMPTY, finalsymbol);
	 * 
	 * }
	 * 
	 * @Test
	 * void getWinnerTestUnfinished() {// Unfinished board
	 * BoardInterface board = UTTTFactory.createBoard();
	 * // Set a mark at a valid position
	 * board.setMarkAt(Symbol.CROSS, 6);
	 * 
	 * // symbol to get the finalsymbol
	 * Symbol finalsymbol = board.getWinner();
	 * 
	 * // final symbol should be empty for unfinished board
	 * assertEquals("Board is unfinished not displaying empty", Symbol.EMPTY,
	 * finalsymbol);
	 * 
	 * }
	 * 
	 * @Test
	 * void getWinnerTestWin() {
	 * BoardInterface board = UTTTFactory.createBoard();
	 * 
	 * board.setMarkAt(Symbol.CROSS, 0);
	 * board.setMarkAt(Symbol.CROSS, 1);
	 * board.setMarkAt(Symbol.CROSS, 2);
	 * 
	 * Symbol finalsymbol = board.getWinner();
	 * 
	 * // final symbol should be empty for unfinished board
	 * assertEquals(Symbol.CROSS, finalsymbol);
	 * 
	 * }
	 * 
	 * @Test
	 * public void getWinnerTest_Tie() {
	 * // Arrange
	 * BoardInterface board = UTTTFactory.createBoard();
	 * board.setMarkAt(Symbol.CROSS, 0);
	 * board.setMarkAt(Symbol.CIRCLE, 1);
	 * board.setMarkAt(Symbol.CROSS, 2);
	 * board.setMarkAt(Symbol.CIRCLE, 3);
	 * board.setMarkAt(Symbol.CIRCLE, 4);
	 * board.setMarkAt(Symbol.CROSS, 5);
	 * board.setMarkAt(Symbol.CIRCLE, 6);
	 * board.setMarkAt(Symbol.CROSS, 7);
	 * board.setMarkAt(Symbol.CIRCLE, 8);
	 * 
	 * // Act
	 * Symbol winner = board.getWinner();
	 * 
	 * // Assert
	 * assertEquals(Symbol.EMPTY, winner);
	 * }
	 */

}
