package org.designpatterns.creational.factorymethod.ex2;

import org.designpatterns.creational.factorymethod.ex2.factory.CarFactory;

/*
 * Video Title: Patrones de diseño: Factory Method
 * Link:  https://youtu.be/Ba9W0VGj6SE
 */

public class FactoryMethodClient {

    public static void main(String[] args) {

        Vehicle car = new CarFactory().createVehicle();
        car.start();

    }
}
