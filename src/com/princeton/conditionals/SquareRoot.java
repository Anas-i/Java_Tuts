package com.princeton.conditionals;

/*
* Use the Newton's method to compute the square root of a positive number x:
* Start with an estimate t. If t is equal to x/t (up to machine precision),
* then t is equal to a square root of x, so the computation is complete.
* If not, refine the estimate by replacing t with the average of t and x/t.
* Each time we perform this update, we get closer to the desired answer.*/

import java.util.Scanner;

public class SquareRoot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Square root finder.\n");
        System.out.print("Enter the number to find its square root: ");
        double number = sc.nextDouble();

        double guess = 0;

        System.out.printf("Square root of %f: %f%n", number , guess);
    }
}
