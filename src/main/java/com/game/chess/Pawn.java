package com.game.chess;

import com.game.chess.enums.Colors;
import com.game.chess.enums.PieceType;

public class Pawn extends Piece {

    public Pawn(Colors color, PieceType type) {
        super(color, type);
    }

    @Override
    public boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol) {
        int direction = (color == Colors.WHITE) ? 1 : -1;

        // simple forward move only (no capture yet)
        return fromCol == toCol && toRow - fromRow == direction;
    }
}
