package uttt.game;

import uttt.utils.Symbol;

public class MarkImplementation implements MarkInterface {
    private Symbol asymbol;
    private int position;

    public MarkImplementation(Symbol symbol, int position) {
        this.asymbol = symbol;

    }

    @Override
    public Symbol getSymbol() {
        return asymbol;
    }

    @Override
    public int getPosition() {
        return position;
    }

    @Override
    public void setSymbol(Symbol symbol) throws IllegalArgumentException {
        if (symbol == Symbol.CIRCLE || symbol == Symbol.CROSS || symbol == Symbol.EMPTY) {
            symbol = asymbol;
        }

    }

}
