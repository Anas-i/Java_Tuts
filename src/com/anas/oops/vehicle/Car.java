package com.anas.oops.vehicle;

public class Car extends Vehicle {

    private int noOfDoors;

    Car(String brand, String model, int speed, int noOfDoors){
        super(brand, model, speed);
        this.noOfDoors = noOfDoors;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Doors: " + noOfDoors);
        System.out.println("-----------------");
    }
}
