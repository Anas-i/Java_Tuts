package com.princeton.basics;

/*
* Write a program that takes two integer inputs x and y and
* prints the Euclidean distance from the point (x, y) to the origin (0, 0).
*
* */

import java.util.Scanner;

public class EuclideanDistance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Euclidean distance.");

        System.out.print("Enter position along x-axis: ");
        int x = sc.nextInt();
        System.out.print("Enter position along y-axis: ");
        int y = sc.nextInt();

        // compute distance to (0, 0)
        double dist = Math.sqrt(x*x + y*y);

        // output distance
        System.out.println("Distance from (" + x + ", " + y + ") to (0, 0) = " + dist);
    }
}
