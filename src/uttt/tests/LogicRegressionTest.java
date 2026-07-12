package uttt.tests;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

import uttt.UTTTFactory;
import uttt.game.BoardInterface;
import uttt.game.Main;
import uttt.game.PlayerInterface;
import uttt.game.SimulatorInterface;
import uttt.game.UserInterface;
import uttt.utils.Move;
import uttt.utils.Symbol;

public class LogicRegressionTest {

    @Test
    public void simulatorShouldStartWithEmptyCurrentPlayerSymbol() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();

        assertSame(Symbol.EMPTY, simulator.getCurrentPlayerSymbol());
    }

    @Test
    public void closedBoardShouldRejectFurtherMovesViaIsMovePossible() {
        BoardInterface board = createWonBoard(Symbol.CROSS);

        assertTrue(board.isClosed());
        assertFalse("A closed board should not accept another move.", board.isMovePossible(3));
    }

    @Test
    public void closedBoardShouldRejectFurtherMovesViaSetMarkAt() {
        BoardInterface board = createWonBoard(Symbol.CROSS);

        assertTrue(board.isClosed());
        assertFalse("A closed board should not allow marks to be placed on empty cells.", board.setMarkAt(Symbol.CIRCLE, 3));
    }

    @Test
    public void simulatorShouldRejectMovesOnClosedBoardsViaSetMarkAt() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        BoardInterface[] boards = createDefaultBoards();
        boards[0] = createWonBoard(Symbol.CROSS);
        simulator.setBoards(boards);
        simulator.setCurrentPlayerSymbol(Symbol.CIRCLE);

        assertFalse("A closed sub-board should not allow another mark.", simulator.setMarkAt(Symbol.CIRCLE, 0, 3));
    }

    @Test
    public void simulatorRunShouldPassTheLiveGameStateToPlayerOne() {
        SimulatorInterface simulator = createSimulatorOneMoveFromCrossWin();

        PlayerInterface playerOne = new AssertingPlayer(simulator, Symbol.CROSS, new Move(2, 2));
        PlayerInterface playerTwo = new FixedMovePlayer(Symbol.CIRCLE, new Move(8, 8));

        simulator.run(playerOne, playerTwo, new RecordingUi());
    }

    @Test
    public void simulatorRunShouldReRequestInvalidMovesFromThePlayerInsteadOfUi() {
        SimulatorInterface simulator = createSimulatorOneMoveFromCrossWin();
        simulator.setIndexNextBoard(2);

        PlayerInterface playerOne = new SequentialPlayer(
                Symbol.CROSS,
                new Move(4, 4),
                new Move(2, 2));
        PlayerInterface playerTwo = new FixedMovePlayer(Symbol.CIRCLE, new Move(8, 8));

        simulator.run(playerOne, playerTwo, new FailOnUserMoveUi());

        assertTrue(simulator.isGameOver());
    }

    @Test
    public void simulatorRunShouldRejectNullPlayersAndUi() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        PlayerInterface player = new FixedMovePlayer(Symbol.CROSS, new Move(0, 0));
        UserInterface ui = new RecordingUi();

        assertThrows(IllegalArgumentException.class, () -> simulator.run(null, player, ui));
        assertThrows(IllegalArgumentException.class, () -> simulator.run(player, null, ui));
        assertThrows(IllegalArgumentException.class, () -> simulator.run(player, player, null));
    }

    @Test
    public void playerShouldRejectNullGameOrUi() {
        PlayerInterface player = UTTTFactory.createHumanPlayer(Symbol.CROSS);
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        UserInterface ui = new RecordingUi();

        assertThrows(IllegalArgumentException.class, () -> player.getPlayerMove((SimulatorInterface) null, ui));
        assertThrows(IllegalArgumentException.class, () -> player.getPlayerMove(simulator, null));
    }

    @Test
    public void mainShouldRejectUnsupportedSimpleMode() {
        assertThrows(UnsupportedOperationException.class, () -> Main.main(new String[] { "true", "true", "false" }));
    }

    private static SimulatorInterface createSimulatorOneMoveFromCrossWin() {
        SimulatorInterface simulator = UTTTFactory.createSimulator();
        BoardInterface[] boards = createDefaultBoards();
        boards[0] = createWonBoard(Symbol.CROSS);
        boards[1] = createWonBoard(Symbol.CROSS);
        boards[2] = createPendingWinningBoard();
        simulator.setBoards(boards);
        return simulator;
    }

    private static BoardInterface[] createDefaultBoards() {
        BoardInterface[] boards = new BoardInterface[9];
        for (int i = 0; i < boards.length; i++) {
            boards[i] = UTTTFactory.createBoard();
        }
        return boards;
    }

    private static BoardInterface createWonBoard(Symbol winner) {
        BoardInterface board = UTTTFactory.createBoard();
        board.setMarkAt(winner, 0);
        board.setMarkAt(winner, 1);
        board.setMarkAt(winner, 2);
        return board;
    }

    private static BoardInterface createPendingWinningBoard() {
        BoardInterface board = UTTTFactory.createBoard();
        board.setMarkAt(Symbol.CROSS, 0);
        board.setMarkAt(Symbol.CROSS, 1);
        return board;
    }

    private static class FixedMovePlayer implements PlayerInterface {
        private final Symbol symbol;
        private final Move move;

        private FixedMovePlayer(Symbol symbol, Move move) {
            this.symbol = symbol;
            this.move = move;
        }

        @Override
        public Symbol getSymbol() {
            return symbol;
        }

        @Override
        public Move getPlayerMove(SimulatorInterface game, UserInterface ui) {
            return move;
        }
    }

    private static final class SequentialPlayer implements PlayerInterface {
        private final Symbol symbol;
        private final Move[] moves;
        private int nextMoveIndex;

        private SequentialPlayer(Symbol symbol, Move... moves) {
            this.symbol = symbol;
            this.moves = moves;
        }

        @Override
        public Symbol getSymbol() {
            return symbol;
        }

        @Override
        public Move getPlayerMove(SimulatorInterface game, UserInterface ui) {
            if (nextMoveIndex >= moves.length) {
                return moves[moves.length - 1];
            }
            return moves[nextMoveIndex++];
        }
    }

    private static final class AssertingPlayer implements PlayerInterface {
        private final SimulatorInterface expectedGame;
        private final Symbol symbol;
        private final Move move;

        private AssertingPlayer(SimulatorInterface expectedGame, Symbol symbol, Move move) {
            this.expectedGame = expectedGame;
            this.symbol = symbol;
            this.move = move;
        }

        @Override
        public Symbol getSymbol() {
            return symbol;
        }

        @Override
        public Move getPlayerMove(SimulatorInterface game, UserInterface ui) {
            assertSame("Players should receive the live simulator instance.", expectedGame, game);
            return move;
        }
    }

    private static class RecordingUi implements UserInterface {
        @Override
        public Move getUserMove() {
            return new Move(0, 0);
        }

        @Override
        public void showGameOverScreen(Symbol winner) {
        }

        @Override
        public void updateScreen(SimulatorInterface game) {
        }

        @Override
        public void updateScreen(BoardInterface game) {
        }

        @Override
        public String getUserInput(String string, String[] possibleAnswers) {
            return possibleAnswers[0];
        }
    }

    private static final class FailOnUserMoveUi extends RecordingUi {
        @Override
        public Move getUserMove() {
            fail("Simulator should ask the player again instead of reading directly from the UI.");
            return null;
        }
    }
}
