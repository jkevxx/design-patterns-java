package org.designpatterns.creational.factorymethod.ex3.model;

import org.designpatterns.creational.factorymethod.ex3.Shipment;

public class Motorcycle implements Shipment {

    @Override
    public void sendPackage() {
        System.out.println("Sending by motorcycle");
    }
}
