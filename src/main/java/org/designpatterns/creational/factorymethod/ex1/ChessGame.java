package org.designpatterns.creational.factorymethod.ex1;

public class ChessGame implements Game {

    private String playerOne;
    private String playerTwo;

    public ChessGame(String playerOne, String playerTwo) {
        this.playerOne = playerOne;
        this.playerTwo = playerTwo;
    }

    @Override
    public void start() {
        System.out.println("Starting Chess game with the players " + this.playerOne + " and " + this.playerTwo);
    }
}
