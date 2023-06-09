package uttt.tests;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

import uttt.UTTTFactory;
import uttt.game.MarkInterface;
import uttt.game.SimulatorInterface;
import uttt.utils.Symbol;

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

	@Test
	public void getSymbolTest() {
		Symbol symbol = Symbol.CROSS;
		MarkInterface mark = UTTTFactory.createMark(symbol, 0); // Create a MarkInterface implementation with symbol
																// CROSS at position 0
		Symbol actualSymbol = mark.getSymbol();
		assertEquals("Expected symbol CROSS", symbol, actualSymbol);
	}

	/*
	 * @Test
	 * public void testGetSymbol() {
	 * Symbol expectedSymbol = Symbol.CROSS;
	 * MarkInterface mark= mark.getSymbol();
	 * Symbol actualSymbol = Symbol.UTTTFactory.getSymbol();
	 * assertEquals(expectedSymbol, actualSymbol);
	 * }
	 */

	@Test
	public void getPositionTest() {
		int position = 5;
		MarkInterface mark = UTTTFactory.createMark(Symbol.CIRCLE, position); // Create a MarkInterface implementation
																				// with symbol CIRCLE at position 5
		int actualPosition = mark.getPosition();
		assertEquals("Expected position 5", position, actualPosition);
	}

	@Test
	public void setSymbolTest() {
		MarkInterface mark = UTTTFactory.createMark(Symbol.EMPTY, 2);
		// Create a MarkInterface implementation with EMPTY at any position
		mark.setSymbol(Symbol.CROSS); // Set the symbol of the mark to C
		Symbol actualSymbol = mark.getSymbol();
		assertEquals("Expected symbol CIRCLE", Symbol.CROSS, actualSymbol);
	}
}
