package com.anas.challenge;

// Converting minutes to hours and minutes format

/*
* Author: Anas Iqbal
* Time: 2 mins 50 secs
* */

import java.util.Scanner;

public class HoursMinutes {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);




        /*System.out.print("Enter the duration in minutes: ");
        int durationInMinutes = input.nextInt();

        int hours = durationInMinutes / 60;
        int minutes = durationInMinutes % 60;

        System.out.println(hours + " hours and " + minutes + " minutes.");
        */


        // Finding pressure of a liquid column using p = ro*g*h
        /*double ro = scanner.nextDouble();
        double height = scanner.nextDouble();
        double pressure = 1.0;

        pressure = ro * height * 9.8;
        System.out.println(pressure);*/

        int distance = scanner.nextInt();
        int time = scanner.nextInt();

        System.out.println((double) distance / time);

        double a = scanner.nextDouble();
        double b = scanner.nextDouble();

        System.out.println(b - a);
        scanner.close();
    }
}
