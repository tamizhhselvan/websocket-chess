package com.game.chess;

import com.game.chess.enums.Colors;
import com.game.chess.enums.State;

public class Game {
    private final String gameId;

    private Player whitePlayer;
    private Player blackPlayer;

    private State state;

    private Board board;

    public Game(String gameId) {
        this.gameId = gameId;

    }

    public Game(String gameId, Player whitePlayer, Player blackPlayer, State state, Board board) {
        this.gameId = gameId;
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.state = state;
        this.board = board;
    }

    public String getGameId() {
        return gameId;
    }

    public Player getWhitePlayer() {
        return whitePlayer;
    }

    public void setWhitePlayer(Player whitePlayer) {
        this.whitePlayer = whitePlayer;
    }

    public Player getBlackPlayer() {
        return blackPlayer;
    }

    public void setBlackPlayer(Player blackPlayer) {
        this.blackPlayer = blackPlayer;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public void joinPlayer(String playerId){
        if(state != State.WAITING){
            throw new IllegalStateException("State is not waiting");
        }

        if(whitePlayer == null){
            whitePlayer = new Player(playerId, Colors.WHITE);
            return;
        }

        if(blackPlayer == null){
            blackPlayer = new Player(playerId, Colors.BLACK);

            state = State.LIVE;
            return;
        }

        throw new IllegalStateException("Room is full");
    }

}
