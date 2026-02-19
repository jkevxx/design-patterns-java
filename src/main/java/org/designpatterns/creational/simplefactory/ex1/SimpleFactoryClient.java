package org.designpatterns.creational.simplefactory.ex1;

/*
 * Video Title:  Factory Method y Simple Factory 🏭
 * Link:  https://youtu.be/s5NR9u_s17M
 */

public class SimpleFactoryClient {

    public static void main(String[] args) {
        Game gameOne = SimpleFactory.createGame("chess");
        System.out.println(gameOne.getClass().getSimpleName());

        Game gameTwo = SimpleFactory.createGame("solitaire");
        System.out.println(gameTwo.getClass().getSimpleName());
    }
}
