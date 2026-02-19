package org.designpatterns.creational.factorymethod.ex2.factory;

import org.designpatterns.creational.factorymethod.ex2.Vehicle;
import org.designpatterns.creational.factorymethod.ex2.model.Plane;

public class PlaneFactory extends VehicleFactory{
    @Override
    public Vehicle createVehicle() {
        return new Plane();
    }
}
