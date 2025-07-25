package games;

import data.Card;

import java.util.*;

public class Blackjack extends CardGame {


    public Blackjack(int deckAmount) {
        super(Card.GenerateDeck(deckAmount, 0));
    }

    @Override
    public void play() {
        List<Card> cards = Arrays.asList(deck);
        Collections.shuffle(cards);
        Queue<Card> playDeck = new LinkedList<>(cards);

        while (!playDeck.isEmpty()) {
            System.out.println(playDeck.poll());
        }
    }
}
