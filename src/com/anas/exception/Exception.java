package com.anas.exception;

import java.util.Scanner;

public class Exception {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Arithmetic Exception Handling.");
        System.out.print("Enter first number: ");
        int firstNum = input.nextInt();
        System.out.print("Enter second number: ");
        int secondNum = input.nextInt();
        int result;
        try{
            result = firstNum/secondNum;
            System.out.println(result);
        } catch (ArithmeticException exception){
            System.out.printf("%s, enter valid values." , exception.getMessage());
        } catch (Throwable th){
            System.out.println("General Exception.");
        }finally {
            System.out.println("Finally.");
        }

    }
}
