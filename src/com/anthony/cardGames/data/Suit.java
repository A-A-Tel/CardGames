package com.anthony.cardGames.data;

public enum Suit {
    HEARTS,
    CLUBS,
    DIAMONDS,
    SPADES;

    @Override
    public String toString() {
        String lowercaseName = name().toLowerCase();
        return lowercaseName.substring(0, 1).toUpperCase() + lowercaseName.substring(1);
    }
}
