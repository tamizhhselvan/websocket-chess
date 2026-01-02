package com.game.chess;

import com.game.chess.enums.Colors;

public class Player {
    String name;
    private final Colors colors;


    public Player(String name, Colors colors) {
        this.name = name;
        this.colors = colors;
    }
}
