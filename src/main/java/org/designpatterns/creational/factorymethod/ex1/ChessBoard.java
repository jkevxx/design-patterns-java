package org.designpatterns.creational.factorymethod.ex1;

public class ChessBoard extends Board {

    public ChessBoard(String[] players) {
        super(players);
    }

    @Override
    Game createGame() {

        String[] players = getPlayers();
        String playerOne = "White";
        String playerTwo = "Black";

        if (players != null && players.length == 2) {
            playerOne = players[0];
            playerTwo = players[1];
        }
//        Game chessgame = new ChessGame(playerOne, playerTwo);
        return new ChessGame(playerOne, playerTwo);
    }
}
