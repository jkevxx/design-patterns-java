package org.designpatterns.creational.factorymethod.ex2.model;

import org.designpatterns.creational.factorymethod.ex2.Vehicle;

public class Car implements Vehicle {
    @Override
    public void start() {
        System.out.println("-> Run car!!");
    }

    @Override
    public void stop() {
        System.out.println("-> Stop car!!");

    }
}
