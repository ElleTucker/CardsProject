import java.util.ArrayList;
import java.util.List;

public class GoldfishDeck extends Deck {

    private final List<Card> deck;

    public GoldfishDeck() {
        deck = new ArrayList<>();
        for(Suit suit: Suit.values()) {
            for(Rank rank: Rank.values()) {
                deck.add(new Card(suit, rank));
            }
        }
    }

    @Override
    public void shuffleDeck() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'shuffleDeck'");
    }

}
