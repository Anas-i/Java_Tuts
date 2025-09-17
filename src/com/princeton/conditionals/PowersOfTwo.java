package com.princeton.conditionals;

import java.util.Scanner;

public class PowersOfTwo {
    public static void main(String[] args) {

        // Read input of power to be raised
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Two exponential.");
        System.out.print("Enter the power: ");
        int exp = scanner.nextInt();

        int pow = 1;
        for (int i = 0; i <= exp; i++ ){ // Count from i = 0 up to power raised
            System.out.printf("2^%d = %d%n" , i ,pow);
            pow = pow * 2; // Double to get the next one
        }
    }
}
