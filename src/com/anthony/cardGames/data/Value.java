package com.anthony.cardGames.data;

public enum Value {
    JOKER,
    TWO,
    THREE,
    FOUR,
    FIVE,
    SIX,
    SEVEN,
    EIGHT,
    NINE,
    TEN,
    JACK,
    QUEEN,
    KING,
    ACE;

    @Override
    public String toString() {
        String lowercaseName = name().toLowerCase();
        return lowercaseName.substring(0, 1).toUpperCase() + lowercaseName.substring(1);
    }
}
