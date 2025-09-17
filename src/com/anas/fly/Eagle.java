package com.anas.fly;

public class Eagle extends Bird{

    public Eagle() {
        super("Eagle");
    }

    @Override
    public void fly() {
        System.out.println("I am eagle and I fly high.");
    }

}
