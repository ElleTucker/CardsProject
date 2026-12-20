public class Card {
    private final Suit suit;
    private final Rank rank;
    
    public Card(Suit theSuit, Rank theRank) {
        suit = theSuit;
        rank = theRank;
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    public String getSymbol() {
        return rank.getSymbol() + suit.getSymbol();
    }
}
