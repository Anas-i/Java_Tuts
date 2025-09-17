package com.anas.fly;

public abstract class Bird implements Flyable {

    private final String breed;

    public Bird(String breed) {
        this.breed = breed;
    }

    public String getBreed() {
        return breed;
    }

    //No nned to mention the abstract method here if you are not overriding it.
    //@Override
    //public abstract void fly();
}
