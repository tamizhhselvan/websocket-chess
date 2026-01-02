package com.game.chess;

import com.game.chess.enums.Colors;
import com.game.chess.enums.PieceType;

public class Board {
    private final Piece[][] grid = new Piece[8][8];

    public Board() {
        // empty board by default
    }

    public Piece getPiece(int row, int col) {
        validateBounds(row, col);
        return grid[row][col];
    }

    public void placePiece(Piece piece, int row, int col) {
        validateBounds(row, col);
        grid[row][col] = piece;
    }

    public void movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        validateBounds(fromRow, fromCol);
        validateBounds(toRow, toCol);

        Piece piece = grid[fromRow][fromCol];
        if (piece == null) {
            throw new IllegalStateException("No piece at source position");
        }

        grid[toRow][toCol] = piece;
        grid[fromRow][fromCol] = null;
    }

    private void validateBounds(int row, int col) {
        if (row < 0 || row >= 8 || col < 0 || col >= 8) {
            throw new IllegalArgumentException("Position out of board");
        }
    }

    public void initialize() {
        // Example: only pawns for now (simplify)
        for (int col = 0; col < 8; col++) {
            grid[1][col] = new Pawn(Colors.WHITE, PieceType.PAWN);
            grid[6][col] = new Pawn(Colors.BLACK), PieceType.PAWN;
        }
    }
}
