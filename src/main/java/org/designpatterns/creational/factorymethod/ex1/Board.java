package org.designpatterns.creational.factorymethod.ex1;

public abstract class Board {

    private Game game;
    private String[] players;

    public Board(String[] players) {
        this.players = players;
    }

    abstract Game createGame();

    public void initialize() {
        this.game = createGame();
        this.game.start();
    }

    public String[] getPlayers() {
        return players;
    }
}
