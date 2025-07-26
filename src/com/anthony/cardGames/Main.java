package com.anthony.cardGames;

import com.anthony.cardGames.games.Blackjack;

public class Main {

    public static void main(String[] args) {

        Blackjack blackjack = new Blackjack(1);

        blackjack.play();
    }
}