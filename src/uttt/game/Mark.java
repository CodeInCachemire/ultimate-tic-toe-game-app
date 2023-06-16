package uttt.game;

import uttt.utils.Symbol;

public class Mark implements MarkInterface {
    private Symbol symbol;
    private int position;

    public Mark(Symbol symbol, int position) {
        this.symbol = symbol;
        this.position = position;
    }

    @Override
    public Symbol getSymbol() {
        return this.symbol;
    }

    @Override
    public int getPosition() {
        return this.position;
    }

    @Override
    public void setSymbol(Symbol symbol) throws IllegalArgumentException {
        if (symbol == null) {
            throw new IllegalArgumentException("Symbol cannot be null");
        }
        if (!(symbol == Symbol.CIRCLE || symbol == Symbol.CROSS || symbol == Symbol.EMPTY)) {
            throw new IllegalArgumentException("Invalid symbol");
        }
        this.symbol = symbol;
    }

}
