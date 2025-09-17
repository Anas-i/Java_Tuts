package com.princeton.basics;

/* The great-circle distance is the shortest path between two points (x1,y1) and (x2,y2)
 * on the surface of a sphere, where the path is constrained to be along the surface.
 *
 * A program that takes four inputs x1, y1, x2, and y2 —
 * the latitude and longitude (in degrees) of two points on the surface of the earth
 * — and prints the great-circle distance (in kilometers) between them.
 *
 * Use the Haversine formula.
 *
 * Hint: The inputs are given in degrees but
 * Java’s trigonometric functions use radians.
 * Use Math.toRadians() to convert from degrees to radians.
 *
 * Author: Anas Iqbal
 * Time: 12 mins 50 secs
 * */

import java.util.Scanner;

public class GreatCircle {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Taking inputs of latitudes and longitudes from the user
        System.out.print("Enter the latitude of first location: ");
        double x1 = scanner.nextDouble();
        System.out.print("Enter the longitude of first location: ");
        double y1 = scanner.nextDouble();
        System.out.print("Enter the latitude of second location: ");
        double x2 = scanner.nextDouble();
        System.out.print("Enter the longitude of second location: ");
        double y2 = scanner.nextDouble();

        //Converting double values of latitudes and longitudes into radians
        double rx1 = Math.toRadians(x1);
        double rx2 = Math.toRadians(x2);
        double ry1 = Math.toRadians(y1);
        double ry2 = Math.toRadians(y2);

        double distance;
        double r = 6371.0;

        distance = (2*r) * Math.asin (Math.sqrt ((Math.pow (Math.sin((rx2 - rx1) / 2) , 2)) +
                Math.cos(rx1) * Math.cos(rx2) * (Math.pow (Math.sin((ry2 - ry1) / 2) , 2)) ));

        System.out.println("The shortest distance between the two points is: " + distance);
    }
}
