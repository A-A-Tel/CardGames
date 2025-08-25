package com.anthony.cardGames;

import com.anthony.cardGames.games.CardGame;
import com.anthony.cardGames.games.Toepen;

public class Main {

    public static void main(String[] args) {

        CardGame game = new Toepen();

        game.play();
    }
}