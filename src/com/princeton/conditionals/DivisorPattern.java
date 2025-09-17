package com.princeton.conditionals;

/*
* A for loop whose body contains another for loop (whose body is an if-else statement)
* and a print statement. It prints a pattern of asterisks where the ith row
* has an asterisk in each position corresponding to divisors of i
* (the same holds true for the columns).
* */

import java.util.Scanner;

public class DivisorPattern {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Divisor pattern.");
        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n ; i++) {
            for (int j = 1; j <= n; j++) {
                if (i % j ==0 || j % i == 0){
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println(i);
        }

    }

}
