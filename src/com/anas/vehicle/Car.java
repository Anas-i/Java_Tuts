package com.anas.vehicle;

public class Car extends Vehicle{
    @Override
    public void service(){
        super.service();
        System.out.println("Your car is being serviced.");
    }
}
