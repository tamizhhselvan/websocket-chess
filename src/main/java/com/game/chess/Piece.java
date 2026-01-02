package com.game.chess;

import com.game.chess.enums.Colors;
import com.game.chess.enums.PieceType;

public abstract class Piece {
    protected final Colors color;
    protected final PieceType type;

    public Piece(Colors color, PieceType type) {
        this.color = color;
        this.type = type;
    }
}
