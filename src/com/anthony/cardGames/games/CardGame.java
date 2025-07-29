package com.anthony.cardGames.games;

import com.anthony.cardGames.data.Card;
import com.anthony.cardGames.data.Value;

import java.util.List;
import java.util.Map;

public abstract class CardGame {

    protected final Card[] deck;

    protected CardGame(Card[] deck) {
        this.deck = deck;
    }

    public abstract void play();

    protected void printHand(List<Card> hand) {
        for (Card card : hand) {
            System.out.println(card);
        }
    }
}
