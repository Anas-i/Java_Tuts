package com.anas.oops.vehicle;

public class Bike extends Vehicle{

    private int gearCount;

    public Bike(String brand, String model, int speed, int gearCount) {
        super(brand, model, speed);
        this.gearCount = gearCount;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Gear count: " + gearCount);
        System.out.println("-----------------");
    }
}
