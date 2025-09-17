package com.princeton.basics;

/*
* A program that converts from CMYK format to RGB format using these mathematical formulas:
    -->
    * -->white = 1−black
    * -->red = 255×white×(1−cyan)
    * -->green = 255×white×(1−magenta)
    * -->blue = 255×white×(1−yellow)
*
* Take four double inputs cyan, magenta, yellow, and black;
* Compute the corresponding RGB values, each rounded to the nearest integer;
* And print the RGB values.
*
*   Author: Anas Iqbal
*   Time: 5 mins 15 secs   */

import java.util.Scanner;

public class CMYKtoRGB {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to CMYK to RGB converter.\n");

        // Taking inputs from the user
        System.out.print("Enter value of cyan: ");
        double cyan = scanner.nextDouble();
        System.out.print("Enter value of magenta: ");
        double magenta = scanner.nextDouble();
        System.out.print("Enter value of yellow: ");
        double yellow = scanner.nextDouble();
        System.out.print("Enter value of black: ");
        double black = scanner.nextDouble();

        double white = 1 - black;

        int red = (int) Math.round((255 * white * (1 - cyan)));
        int green = (int) Math.round((255 * white * (1 - magenta)));
        int blue = (int) Math.round((255 * white * (1 - yellow)));

        System.out.println("Red = " + red);
        System.out.println("Green = " + green);
        System.out.println("Blue = " + blue);
    }
}

