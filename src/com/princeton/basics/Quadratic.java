package com.princeton.basics;

/*
 * Program to Find all Roots of a Quadratic Equation
 *
 * Take three inputs from the a, b and c, (with 'a' not equal to zero).
 * Solve for the roots of ax² + bx + c = 0, where a, b, and c are constants and 'x' is the variable.
 *
 *  Discriminant(b^2 - 4ac) of a quadratic equation specifies the nature of roots. That is,
 *  -->if discriminant > 0, roots are real and different
 *  -->if discriminant == 0, roots are real and equal
 *  -->if discriminant < 0, roots are complex and different
 *
 *  Quadratic Formula : (-b ± √(b² - 4ac)) / 2a (Two values)
 *
 *  Author: Anas Iqbal
 * Time: 12 mins 20 secs
 *  */

import java.util.Scanner;

public class Quadratic {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Quadratic Equation root finder in ax² + bx +c = 0.");

        System.out.print("Enter the value of 'a': ");
        int a = sc.nextInt();
        System.out.print("Enter the value of 'b': ");
        int b = sc.nextInt();
        System.out.print("Enter the value of 'c': ");
        int c = sc.nextInt();

        double root1;
        double root2;

        // Validation whether 'a' is a non-zero integer.
        if (a == 0){
            System.out.println("The value of 'a' cannot be zero. Please enter a valid input!");
        }

        else {
            int discriminant = (b*b) - (4*a*c);

            if (discriminant > 0){
                System.out.println("Roots are real and different.");
                root1 = (-b + Math.sqrt(discriminant)) / 2*a;
                root2 = (-b - Math.sqrt(discriminant)) / 2*a;
                System.out.printf("The roots are %f & %f.", root1 , root2);
            }
            else if (discriminant == 0) {
                System.out.println("Roots are real and equal.");
                root1 = root2 = (-b + Math.sqrt(discriminant)) / 2*a;
                System.out.printf("The root is %f.", root1);
            }
            else {
                System.out.println("Roots are complex and different. Cannot be computed!");
            }
        }

    }


    //Methods to solve the same thing
    public static int discriminant(int a, int b, int c){
        return (b*b) - (4*a*c);
    }

    public static void findRoots(int a, int b, int c){

        int discriminant = (b*b) - (4*a*c);

        if (discriminant > 0){
            System.out.println("Roots are real and different.");
            double root1 = (-b + Math.sqrt(discriminant)) / 2*a;
            double root2 = (-b - Math.sqrt(discriminant)) / 2*a;
            System.out.printf("The roots are %f & %f.", root1 , root2);
        }
        else if (discriminant == 0) {
            System.out.println("Roots are real and equal.");
            double root = (-b + Math.sqrt(discriminant)) / 2*a;
            System.out.printf("The root is %f.", root);
        }
        else {
            System.out.println("Roots are complex and different. Cannot be computed!");
        }
    }
}
