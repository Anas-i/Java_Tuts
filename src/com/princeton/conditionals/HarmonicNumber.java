package com.princeton.conditionals;

import java.util.Scanner;

public class HarmonicNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Divisor pattern.");
        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        double harmonic = 1.0;
        for (double i = 2; i <= n; i++) {
            harmonic += (1/i);
        }
        System.out.println(harmonic);
    }
}
