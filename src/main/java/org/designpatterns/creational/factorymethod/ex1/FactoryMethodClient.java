package org.designpatterns.creational.factorymethod.ex1;

/*
 * Video Title:  Factory Method y Simple Factory 🏭
 * Link:  https://youtu.be/s5NR9u_s17M
 */


public class FactoryMethodClient {

    public static void main(String[] args) {
        String[] chessPlayers = {"Kevin Paez", "Keitaro Urashima"};

        ChessBoard chessBoard = new ChessBoard(chessPlayers);
        chessBoard.initialize();

        String[] solitairePlayer = {"Escanor"};

        SolitaireBoard solitaireBoard = new SolitaireBoard(solitairePlayer);
        solitaireBoard.initialize();
    }
}
