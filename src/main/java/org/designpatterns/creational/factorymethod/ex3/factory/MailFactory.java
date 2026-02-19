package org.designpatterns.creational.factorymethod.ex3.factory;

import org.designpatterns.creational.factorymethod.ex3.Shipment;
import org.designpatterns.creational.factorymethod.ex3.model.Mail;

public class MailFactory extends ShipmentsFactory {

    @Override
    protected Shipment createShipment() {
        return new Mail();
    }
}
