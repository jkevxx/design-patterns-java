package org.designpatterns.creational.factorymethod.ex3.model;

import org.designpatterns.creational.factorymethod.ex3.Shipment;

public class Truck implements Shipment {

    @Override
    public void sendPackage() {
        System.out.println("Sending by truck...");
    }
}
