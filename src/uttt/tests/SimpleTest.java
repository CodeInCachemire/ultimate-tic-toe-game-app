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
	public void testSetSymbolInvalid() {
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

	/*
	 * @Test
	 * public void getMarkstestEmptyBoardwithlength() {
	 * 
	 * BoardInterface board = UTTTFactory.createBoard();
	 * MarkInterface[] marks = board.getMarks();
	 * assertEquals("Wrong length of array marks", 9, marks.length);
	 * for (MarkInterface currentmark : marks) {
	 * assertEquals(Symbol.EMPTY, currentmark.getSymbol());
	 * }
	 * }
	 */

	@Test
	public void getMarkstestEmptyBoardwithlength() {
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
	public void testGetMarksAfterSettingMarks() {
		// Test the getMarks() method after setting marks on the board
		BoardInterface board = UTTTFactory.createBoard();

		// Set marks on the board at let's say 4 random places
		MarkInterface[] marks = new MarkInterface[9];
		marks[0] = UTTTFactory.createMark(Symbol.CROSS, 0);

		marks[3] = UTTTFactory.createMark(Symbol.CIRCLE, 3);
		marks[6] = UTTTFactory.createMark(Symbol.CROSS, 6);
		marks[2] = UTTTFactory.createMark(Symbol.CROSS, 2);
		board.setMarks(marks);

		// get marks we have set from the board
		MarkInterface[] the_setMarks = board.getMarks();

		// Ensure the marks we set are the same as the same as the ones we got
		assertArrayEquals(marks, the_setMarks);

	}

}
