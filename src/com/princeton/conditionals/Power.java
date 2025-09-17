package com.princeton.conditionals;

import java.util.Scanner;

public class Power {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to power finder.");
        System.out.print("Enter the base: ");
        int base = sc.nextInt();
        System.out.print("Enter the exponent: ");
        int exponent = sc.nextInt();
        System.out.println(power(base, exponent));
    }


    public static long power(int base, int exponent){
        int power = 1;
        for (int i = 1; i <= exponent; i++) {
            power = power * base;
            System.out.printf("%d^%d = %d%n" , base, i ,power);
        }
        return power;
    }
}
