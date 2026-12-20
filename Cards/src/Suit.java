public enum Suit {
    Hearts('H'),
    Spades('S'),
    Clubs('C'),
    Diamonds('D');

    private final char symbol;

    private Suit(char theSymbol) {
        symbol = theSymbol;
    }
    public char getSymbol() {
        return symbol;
    }
}
