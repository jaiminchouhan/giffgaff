package org.giffgaff.codingchallenge;

public enum Coin {

    TWO_POUNDS(200, "£", "prefix"),
    ONE_POUND(100, "£", "prefix"),
    FIFTY_PENCE(50, "p", "postfix"),
    TWENTY_PENCE(20, "p", "postfix"),
    TEN_PENCE(10, "p", "postfix"),
    FIVE_PENCE(5, "p", "postfix"),
    TWO_PENCE(2, "p", "postfix"),
    ONE_PENCE(1, "p", "postfix");

    private final int valueInPence;
    private final String symbol;
    private final String symbolCategory;

    Coin(int valueInPence, String symbol, String symbolCategory) {
        this.valueInPence = valueInPence;
        this.symbol = symbol;
        this.symbolCategory = symbolCategory;
    }

    // Getter for value in pence
    public int getValueInPence() {
        return valueInPence;
    }

    // Getter for coin name
    public String getSymbol() {
        return symbol;
    }

    public String getSymbolCategory() {
        return symbolCategory;
    }
}
