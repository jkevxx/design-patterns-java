package org.designpatterns.creational.factorymethod.ex2.factory;

import org.designpatterns.creational.factorymethod.ex2.Vehicle;
import org.designpatterns.creational.factorymethod.ex2.model.Motorcycle;

public class MotorcycleFactory extends VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new Motorcycle();
    }
}
