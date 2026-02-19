package org.designpatterns.creational.factorymethod.ex3.factory;

import org.designpatterns.creational.factorymethod.ex3.Shipment;

public abstract class ShipmentsFactory {

    protected abstract Shipment createShipment();

    public void processShipment(){
        Shipment shipment = createShipment();
        shipment.sendPackage();
    }
}
