package org.designpatterns.creational.factorymethod.ex3.factory;

import org.designpatterns.creational.factorymethod.ex3.Shipment;
import org.designpatterns.creational.factorymethod.ex3.model.Motorcycle;

public class MotorcycleFactory extends ShipmentsFactory {

    @Override
    protected Shipment createShipment() {
        return new Motorcycle();
    }
}
