package games;

import data.Card;
import data.Value;

import java.util.*;

@SuppressWarnings("SuspiciousMethodCalls")
public class Blackjack extends CardGame {

    public Blackjack(int deckAmount) {

        super(Card.GenerateDeck(deckAmount, 0), Map.ofEntries(Map.entry(Value.TWO, 2), Map.entry(Value.THREE, 3), Map.entry(Value.FOUR, 4), Map.entry(Value.FIVE, 5), Map.entry(Value.SIX, 6), Map.entry(Value.SEVEN, 7), Map.entry(Value.EIGHT, 8), Map.entry(Value.NINE, 9), Map.entry(Value.TEN, 10), Map.entry(Value.JACK, 10), Map.entry(Value.QUEEN, 10), Map.entry(Value.KING, 10), Map.entry(Value.ACE, 11)));
    }

    @Override
    public void play() {
        List<Card> cards = Arrays.asList(deck);
        Collections.shuffle(cards);
        Queue<Card> playDeck = new LinkedList<>(cards);

        ArrayList<Card>
                dealerHand = new ArrayList<>(),
                playerHand = new ArrayList<>();

        // Correct blackjack dealing order
        playerHand.add(playDeck.poll());
        dealerHand.add(playDeck.poll());
        playerHand.add(playDeck.poll());
        playerHand.add(playDeck.poll());
        dealerHand.add(playDeck.poll());

        System.out.println("Dealer's upcard is a " + dealerHand.getLast().toString() + " (" + cardValues.get(dealerHand.getLast().getValue()) + ")\n");

        System.out.println("Your hand (" + calculateScore(playerHand) + "): ");
        printHand(playerHand);
    }

    private int calculateScore(List<Card> cards) {
        int score = 0;
        int aceCount = 0;

        for (Card card : cards) {
            Value value = card.getValue();
            if (value == Value.ACE) aceCount++;
            score += cardValues.get(value);
        }

        // Blackjack allows aces to have a value of one when exceeding 21
        while (aceCount > 0 && score > 21) {
            score -= 10;
            aceCount--;
        }

        return score;
    }
}
