package com.anas.oops.vehicle;

public class TestVehicle {

    public static void main(String[] args) {
        Vehicle v1 = new Car("Toyota", "Corolla", 180, 4);
        Vehicle v2 = new Bike("Yamaha", "R15", 150, 6);

        // Polymorphism in action
        v1.displayInfo();
        v2.displayInfo();
    }
}
