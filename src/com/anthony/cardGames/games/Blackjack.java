package com.anthony.cardGames.games;

import com.anthony.cardGames.data.Card;

import java.util.*;

public class Blackjack extends CardGame {

    public Blackjack(int deckAmount) {
        super(Card.GenerateDeck(deckAmount, 0));
        setMap();
    }

    private void printScore(List<Card> hand) {
        System.out.println("Score: " + calculateBlackjackScore(hand));
        printHand(hand);
        System.out.println();
    }

    private void playHand(ArrayList<Card> hand, Queue<Card> playDeck) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Do you want to hit? y/n");
        System.out.println("Your hand: ");
        printScore(hand);

        while (calculateBlackjackScore(hand) < 21 && "y".equalsIgnoreCase(sc.nextLine())) {
            System.out.println("Do you want to hit? y/n");
            hand.add(playDeck.poll());
            printScore(hand);
        }
    }

    private void dealerPlayHand(ArrayList<Card> hand, Queue<Card> playDeck, int playerScore) {

        int score = calculateBlackjackScore(hand);

        System.out.println("Dealer's hand: ");
        printScore(hand);

        while (score <= 21 && score < playerScore) {
            hand.add(playDeck.poll());

            System.out.println("Dealer's hand: ");
            printScore(hand);

            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            score = calculateBlackjackScore(hand);
        }
    }

    private native void setMap();

    private native int calculateBlackjackScore(List<Card> cards);

    @Override
    public void play() {

        System.out.println("\n\n--------------------------------\n\n");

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
        if (calculateBlackjackScore(dealerHand) == 21) {
            System.out.println("The dealer has blackjack!\n");
            return;
        }

        System.out.println("Dealer does not have blackjack.");
        System.out.println("Dealer's upcard is a " + dealerHand.getLast().toString() + "\n");

        playHand(playerHand, playDeck);

        playerScore = calculateBlackjackScore(playerHand);

        if (playerScore > 21) {
            System.out.println("You're bust!");
            return;
        }

        dealerPlayHand(dealerHand, playDeck, playerScore);

        dealerScore = calculateBlackjackScore(dealerHand);

        if (dealerScore > 21) {
            System.out.println("Dealer's bust!\n");
        } else if (dealerScore == playerScore) {
            System.out.println("Tied!\n");
        } else if (dealerScore > playerScore) {
            System.out.println("Dealer's won!\n");
        } else {
            System.out.println("You won!\n");
        }
    }

    static {
        System.loadLibrary("native");
    }
}
