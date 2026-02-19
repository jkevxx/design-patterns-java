package org.designpatterns.creational.factorymethod.ex3;

import org.designpatterns.creational.factorymethod.ex3.factory.MailFactory;
import org.designpatterns.creational.factorymethod.ex3.factory.MotorcycleFactory;
import org.designpatterns.creational.factorymethod.ex3.factory.ShipmentsFactory;
import org.designpatterns.creational.factorymethod.ex3.factory.TruckFactory;

/*
 * Video Title: PATRÓN FACTORY METHOD el patrón que NO DECEPCIONA
 * Link:  https://youtu.be/iPkq6s7nrus
 */

public class FactoryMethodClient {

    public static void main(String[] args) {

        ShipmentsFactory mail = new MailFactory();
        mail.processShipment();

        ShipmentsFactory motorcycle = new MotorcycleFactory();
        motorcycle.processShipment();

        ShipmentsFactory truck = new TruckFactory();
        truck.processShipment();
    }
}
