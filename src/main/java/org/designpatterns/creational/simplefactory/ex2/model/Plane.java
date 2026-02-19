package org.designpatterns.creational.simplefactory.ex2.model;

import org.designpatterns.creational.simplefactory.ex2.Vehicle;

public class Plane implements Vehicle {
    @Override
    public void start() {
        System.out.println("-> Run Plan!!");
    }

    @Override
    public void stop() {
        System.out.println("-> Stop Plane!!");

    }

    public void fly(){
        System.out.println("-> Take off the Plane!!");
    }
}
