package games;

import data.Card;

public abstract class CardGame {

    protected final Card[] deck;

    protected CardGame(Card[] deck) {
        this.deck = deck;
    }

    public abstract void play();
}
