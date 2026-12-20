
import java.util.ArrayList;
import java.util.List;

public class Deck {
    private final List<Card> deck;

    public Deck() {
        deck = new ArrayList<>();
        for(Suit suit: Suit.values()) {
            for(Rank rank: Rank.values()) {
                deck.add(new Card(suit, rank));
            }
        }
    }

    public void printDeck() {
        for(Card card: deck) {
            System.out.println(card.getSymbol());
        }
    }
}
