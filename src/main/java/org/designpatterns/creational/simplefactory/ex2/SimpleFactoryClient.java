package org.designpatterns.creational.simplefactory.ex2;

/*
 * Video Title: Patrones de diseño: Factory Method
 * Link:  https://youtu.be/Ba9W0VGj6SE
 */

public class SimpleFactoryClient {

    public static void main(String[] args) {

        VehicleFactory vehicleFactory = new VehicleFactory();

        Vehicle car = vehicleFactory.createVehicle("Car");
        car.start();

    }
}
