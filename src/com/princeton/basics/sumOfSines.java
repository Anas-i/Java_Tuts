package com.princeton.basics;

/*
* A program that takes a double input 't' (in degrees)
* and prints the value of sin(2t) + sin(3t).
* */

import java.util.Scanner;

public class sumOfSines {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter 't': ");
        double t = scanner.nextDouble();
        double tInRads = Math.toRadians(t);

        System.out.println(Math.sin(2*tInRads) + Math.sin(3*tInRads));

    }
}
