package org.designpatterns.creational.simplefactory.ex2.model;

import org.designpatterns.creational.simplefactory.ex2.Vehicle;

public class Truck implements Vehicle {
    @Override
    public void start() {
        System.out.println("-> Run Truck!!");
    }

    @Override
    public void stop() {
        System.out.println("-> Stop Truck!!");

    }
}
