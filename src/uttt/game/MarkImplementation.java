package uttt.game;

import uttt.utils.Symbol;

public class MarkImplementation implements MarkInterface {

    private Symbol symbol;
    private int position;

    public MarkImplementation(Symbol symbol, int position) {
        this.symbol = symbol;
        this.position = position;
    }

    @Override
    public Symbol getSymbol() {

        return symbol;
    }

    @Override
    public int getPosition() {
        return position;
    }

    @Override
    public void setSymbol(Symbol symbol) throws IllegalArgumentException {

        if (symbol == null) {
            throw new IllegalArgumentException("Symbol cannot be null.");
        }
        this.symbol = symbol;
    }

}
