package com.princeton.basics;

/*
* A program that prints five uniform random numbers between 0 and 1,
* their average value, and their minimum and maximum values.
* Using only Math functions, (no loops or conditionals).
*
* Author: Anas Iqbal
* Time taken: 9 min 20 secs */

public class UniformRandomNumbers {
    public static void main(String[] args) {

        //Declaring five double variables
        // Initializing them with five random values using math.random
        double random1 = Math.random();
        double random2 = Math.random();
        double random3 = Math.random();
        double random4 = Math.random();
        double random5 = Math.random();

        //Declaring avg variable and computing the averages
        double avg = (random1 + random2 + random3 + random4 +random5) / 5;

        //Printing out the values
        System.out.println(random1);
        System.out.println(random2);
        System.out.println(random3);
        System.out.println(random4);
        System.out.println(random5);

        // Using nested Math.max and Math.min to find maximum and minimum values
        System.out.println("Maximum value: " +
                Math.max(Math.max( (Math.max(random1, random2)), (Math.max(random3, random4)) ) ,random5));
        System.out.println("Minimum value: " +
                Math.min(Math.min( (Math.max(random1, random2)), (Math.min(random3, random4)) ) ,random5));
        System.out.println("Average value: " + avg);


    }
}
