package com.princeton.basics;

/* Takes three integer input from the user and determine whether
they constitute the side lengths of some right-angled triangle.

* Conditions that are necessary and sufficient:
    --> Each integer must be positive.
    --> The sum of the squares of any two sides must equal to the square of the third side.

   (No conditionals and loops.)

   Author: Anas Iqbal
   Time: 6 min 20 secs
* */

import java.util.Scanner;

public class RightTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome, to right-angled triangle checker.");

        // Taking side inputs from the user
        System.out.print("Enter the sides of the triangle: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();


        //Checking the conditions
        boolean areSidesPositive = (a>0 && b>0 && c>0);
        boolean isHypotenuse =
                ((a*a == b*b + c*c) || (b*b == a*a + c*c) || (c*c == a*a + b*b));

        //Validating whether RightAngled by checking both the conditions
        boolean isRightAngled = (areSidesPositive && isHypotenuse);

        //Printing the result
        System.out.println("It is a right-angled triangle: " + isRightAngled);

    }
}
