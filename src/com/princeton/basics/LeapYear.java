package com.princeton.basics;


import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to leap year checker");
        System.out.print("Please enter the year that you want to check: ");
        int year = input.nextInt();
        boolean isLeapYear = isLeapYear(year);
        System.out.println("The year is " + (isLeapYear ? "a leap" : "not a leap" + " year."));

    }
    public static boolean isLeapYear(int year){
        if ((year % 4 == 0 && !(year % 100 ==0)) || year % 400 ==0){
            return true;
        }
        return false;
    }
}
