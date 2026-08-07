package org.designpatterns.creational.builder.ex1;

import org.designpatterns.creational.builder.ex1.domain.Address;
import org.designpatterns.creational.builder.ex1.domain.Contact;
import org.designpatterns.creational.builder.ex1.domain.Phone;

public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee.EmployeeBuilder()
                .setName("Kevin")
                .setAge(26)
                .setGender("Man")

                .setAddress(new Address("Street 88", "Puebla", "Mexico", "21243"))

                .setPhone("3322112233", "+22", "cellphone")
                .setPhone(new Phone("5544332211", "+33", "office"))

                .setContact(new Contact(
                        "Kevin",
                        new Phone("5544332211", "+33", "office"),
                        new Address("Street 88", "Puebla", "Mexico", "21243")
                        ))
                .build();

        System.out.println("Employee -> " + employee);
    }
}
