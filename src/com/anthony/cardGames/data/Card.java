package com.anthony.cardGames.data;

public class Card {

    private final Suit suit;

    private final Value value;

    public Card(Suit suit, Value value) {
        this.suit = suit;
        this.value = value;
    }

    public Suit getSuit() {
        return suit;
    }

    public Value getValue() {
        return value;
    }

    @Override
    public String toString() {
        if (value != Value.JOKER) return value.toString() + " of " + suit;
        return (suit == Suit.DIAMONDS || suit == Suit.HEARTS ? "Red" : "Black") + " Joker";
    }

    public static Card[] GenerateDeck(int deckAmount, int jokerAmount) {

        Card[] deck = new Card[52 * deckAmount + jokerAmount];

        Suit[] suits = Suit.values();

        int index = 0;

        for (int i = 0; i < deckAmount; i++) {
            for (Suit suit : suits) {
                for (Value value : Value.values()) {
                    if (value == Value.JOKER) continue;
                    deck[index] = new Card(suit, value);
                    index++;
                }
            }
        }

        for (int i = 0; i < jokerAmount; i++, index++) {
            deck[index] = new Card(suits[i % suits.length], Value.JOKER);
        }

        return deck;
    }
}
