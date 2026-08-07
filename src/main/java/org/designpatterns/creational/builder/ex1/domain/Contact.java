package org.designpatterns.creational.builder.ex1.domain;

public class Contact {

    private String name;
    private Phone phone;
    private Address addres;

    public Contact() {
    }

    public Contact(String name, Phone phone, Address addres) {
        this.name = name;
        this.phone = phone;
        this.addres = addres;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Phone getPhone() {
        return phone;
    }

    public void setPhone(Phone phone) {
        this.phone = phone;
    }

    public Address getAddres() {
        return addres;
    }

    public void setAddres(Address addres) {
        this.addres = addres;
    }

    @Override
    public String toString() {
        return "Contact{" +
                "name='" + name + '\'' +
                ", phone=" + phone +
                ", addres=" + addres +
                '}';
    }
}
