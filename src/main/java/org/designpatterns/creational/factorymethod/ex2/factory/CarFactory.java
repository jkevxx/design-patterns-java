package org.designpatterns.creational.factorymethod.ex2.factory;

import org.designpatterns.creational.factorymethod.ex2.Vehicle;
import org.designpatterns.creational.factorymethod.ex2.model.Car;

public class CarFactory extends VehicleFactory{

    @Override
    public Vehicle createVehicle() {
        return new Car();
    }
}
