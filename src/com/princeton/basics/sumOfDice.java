package com.princeton.basics;

/*
* A program that prints the sum of two random integers between 1 and 6
* (such as you might get when rolling dice).
* */

public class sumOfDice {
    public static void main(String[] args) {

        int a = (int) (Math.ceil(Math.random() * 6));
        int b = (int) (Math.ceil(Math.random() * 6));
        int sum = a + b;
        System.out.println(sum);

    }
}
