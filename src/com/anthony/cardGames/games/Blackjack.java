package com.anthony.cardGames.games;

import com.anthony.cardGames.data.Card;
import com.anthony.cardGames.data.Value;

import java.util.*;

public class Blackjack extends CardGame {

    public Blackjack(int deckAmount) {

        super(Card.GenerateDeck(deckAmount, 0), Map.ofEntries(Map.entry(Value.TWO, 2), Map.entry(Value.THREE, 3), Map.entry(Value.FOUR, 4), Map.entry(Value.FIVE, 5), Map.entry(Value.SIX, 6), Map.entry(Value.SEVEN, 7), Map.entry(Value.EIGHT, 8), Map.entry(Value.NINE, 9), Map.entry(Value.TEN, 10), Map.entry(Value.JACK, 10), Map.entry(Value.QUEEN, 10), Map.entry(Value.KING, 10), Map.entry(Value.ACE, 11)));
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

    private void printScore(List<Card> hand) {
        System.out.println("Score: " + calculateScore(hand));
        printHand(hand);
        System.out.println();
    }

    private void playHand(ArrayList<Card> hand, Queue<Card> playDeck) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Do you want to hit? y/n");
        System.out.println("Your hand: ");
        printScore(hand);

        while (calculateScore(hand) < 21 && "y".equalsIgnoreCase(sc.nextLine())) {
            System.out.println("Do you want to hit? y/n");
            hand.add(playDeck.poll());
            printScore(hand);
        }
    }

    private void playHandDealer(ArrayList<Card> hand, Queue<Card> playDeck, int playerScore) {

        int score = calculateScore(hand);

        System.out.println("Dealer's hand: ");
        printScore(hand);

        while (score <= 21 && score < playerScore) {
            hand.add(playDeck.poll());

            System.out.println("Dealer's hand: ");
            printScore(hand);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            score = calculateScore(hand);
        }
    }

    @Override
    public void play() {

        int playerScore;
        int dealerScore;

        List<Card> cards = Arrays.asList(deck);
        Collections.shuffle(cards);
        Queue<Card> playDeck = new LinkedList<>(cards);

        ArrayList<Card> dealerHand = new ArrayList<>(), playerHand = new ArrayList<>();

        // Correct blackjack dealing order
        playerHand.add(playDeck.poll());
        dealerHand.add(playDeck.poll());
        playerHand.add(playDeck.poll());
        dealerHand.add(playDeck.poll());

        // The game may not begin if the dealer has blackjack
        if (calculateScore(dealerHand) == 21) {
            System.out.println("The dealer has blackjack!");
            return;
        }

        System.out.println("Dealer's upcard is a " + dealerHand.getLast().toString() + " (" + cardValues.get(dealerHand.getLast().getValue()) + ")");
        System.out.println("Dealer does not have blackjack.\n");

        playHand(playerHand, playDeck);

        playerScore = calculateScore(playerHand);

        if (playerScore > 21) {
            System.out.println("You're bust!");
            return;
        }

        playHandDealer(dealerHand, playDeck, playerScore);

        dealerScore = calculateScore(dealerHand);

        if (dealerScore > 21) {
            System.out.println("Dealer's bust!");
        } else if (dealerScore == playerScore) {
            System.out.println("Tied!");
        } else if (dealerScore > playerScore) {
            System.out.println("Dealer's won!");
        } else {
            System.out.println("You won!");
        }
    }
}
