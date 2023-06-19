package uttt.game;

import java.util.Random;

import uttt.utils.Move;
import uttt.utils.Symbol;

public class Player implements PlayerInterface {
    // private Move move;
    private Symbol symbol = Symbol.CROSS;

    public Player(Symbol symbol) {
        this.symbol = symbol;
    }

    @Override
    public Symbol getSymbol() {
        return this.symbol;

    }

    @Override
    public Move getPlayerMove(SimulatorInterface game, UserInterface ui) throws IllegalArgumentException {
        if (ui == null || game == null) {
            throw new IllegalArgumentException("Game cannot be null/UI too");
        }

        /*
         * if (game.getCurrentPlayerSymbol() != this.getSymbol()) {
         * throw new IllegalArgumentException("Not the correct turn of this player");
         * }
         */

        return ui.getUserMove();

    }
}
