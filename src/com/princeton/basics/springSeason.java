package com.princeton.basics;

/*
*  A program that takes two int values m and d and
*  prints true if day d of month m is between March 20 (m = 3, d =20)
* and June 20 (m = 6, d = 20), false otherwise.
 * */

import java.util.Scanner;

public class springSeason {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter month in number: ");
        int month = sc.nextInt();
        System.out.print("Enter date: ");
        int day = sc.nextInt();

       // boolean isSpring = (month >= 3 && month<= 6) && (day)
        boolean isSpring =  (month == 3 && day >= 20 && day <= 31)
                || (month == 4 && day >=  1 && day <= 30)
                || (month == 5 && day >=  1 && day <= 31)
                || (month == 6 && day >=  1 && day <= 20);

        System.out.println(isSpring);
    }
}
