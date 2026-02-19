package org.designpatterns.creational.factorymethod.ex1;

public class SolitaireBoard extends Board {

    public SolitaireBoard(String[] players) {
        super(players);
    }

    @Override
    Game createGame() {

        String[] players = getPlayers();
        String player = "Player";

        if (players != null && players.length > 0) {
            player = players[0];
        }

        return new SolitaireGame(player);
    }
}
