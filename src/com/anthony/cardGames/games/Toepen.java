package com.anthony.cardGames.games;

import com.anthony.cardGames.data.Card;
import com.anthony.cardGames.data.Suit;
import com.anthony.cardGames.data.Value;

import java.util.*;

public class Toepen extends CardGame {

    public Toepen() {
        super(Card.GenerateDeck(1, 0));
    }

    @Override
    public void play() {
        LinkedList<Card> cards = new LinkedList<>(Arrays.asList(deck));
        Card[][] hands = new Card[4][4];

        // You toep with all cards above 6
        cards.removeIf(card -> card.getValue().ordinal() < 7);

        Collections.shuffle(cards);

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 4; j++) {
                hands[j][i] = cards.poll();
                hands[j][i+2] = cards.poll();
            }
        }

        // index 0 is the player, they will always go first
        int winner = 0;

        // game loop
        for (int i = 0; i < 4; i++) {

            if (winner == 0) {

            }

        }
    }
}
