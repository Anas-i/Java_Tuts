package com.princeton.basics;

import java.util.Scanner;

/*
* A program that takes three integer and prints them in ascending order.
* Use Math.min() and Math.max(). (No loops and conditionals.)
*
* Author: Anas Iqbal
* Time : 6 min 30 secs */

public class ThreeSort {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        //Computation of max and min
        int maxNum = Math.max( (Math.max(num1, num2)), num3);
        int minNum = Math.min( (Math.min(num1, num2)), num3);

        //Computation of the median number
        //Since among num1, num2 and num3 we have a max and min.
        //So adding (num1, num2 and num3) and subtracting max and min values will provide median
        int median = num1 + num2 + num3 - maxNum - minNum;

        System.out.println(minNum);
        System.out.println(median);
        System.out.println(maxNum);
    }

}
