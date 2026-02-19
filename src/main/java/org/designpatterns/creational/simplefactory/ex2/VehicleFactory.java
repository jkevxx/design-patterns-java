package org.designpatterns.creational.simplefactory.ex2;

import org.designpatterns.creational.simplefactory.ex2.model.Car;
import org.designpatterns.creational.simplefactory.ex2.model.Motorcycle;
import org.designpatterns.creational.simplefactory.ex2.model.Plane;
import org.designpatterns.creational.simplefactory.ex2.model.Truck;

public class VehicleFactory {

    public Vehicle createVehicle(String typeOfVehicle){

        if(typeOfVehicle.equalsIgnoreCase("car")){
            return new Car();
        }

        if(typeOfVehicle.equalsIgnoreCase("motorcycle")){
            return new Motorcycle();
        }

        if(typeOfVehicle.equalsIgnoreCase("truck")){
            return new Truck();
        }

        if(typeOfVehicle.equalsIgnoreCase("plane")){
            return new Plane();
        }



        return null;
    }
}
