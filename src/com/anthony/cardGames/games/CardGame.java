package com.anthony.cardGames.games;

import com.anthony.cardGames.data.Card;
import com.anthony.cardGames.data.Value;

import java.util.List;
import java.util.Map;

public abstract class CardGame {

    protected final Card[] deck;

    protected final Map<Value, Integer> cardValues;

    protected CardGame(Card[] deck, Map<Value, Integer> cardValues) {
        this.deck = deck;
        this.cardValues = cardValues;
    }

    public abstract void play();

    protected void printHand(List<Card> hand) {
        for (Card card : hand) {
            System.out.println(card);
        }
    }
}
