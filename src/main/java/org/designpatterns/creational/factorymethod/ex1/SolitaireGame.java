package org.designpatterns.creational.factorymethod.ex1;

public class SolitaireGame implements Game {

    private String player;

    public SolitaireGame(String player) {
        this.player = player;
    }

    @Override
    public void start() {
        System.out.println("Starting Solitaire game with player " + this.player);
    }
}
