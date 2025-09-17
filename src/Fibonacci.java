import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Fibonacci Series");
        System.out.print("Please, enter the number of elements to be printed: ");
        int terms = input.nextInt();

        //Using loop method
        System.out.println("Here's the fibonacci series: ");
        printFibonacci(terms);
        System.out.println();


        //Using recursion method
        for (int i = 1; i <= terms; i++) {
            System.out.print(fibonacciRecursion(i) + "  ");
        }
    }


    //Fibonacci using loops
    static void printFibonacci(int terms){
        if (terms <= 0){
            return;
        }
        System.out.print("0  ");

        if (terms == 1){
            return;
        }
        System.out.print("1  ");

        int first = 0 , second = 1;
        for (int i = 1; i < terms - 1; i++) {
            int third = first + second;
            System.out.print(third + "  ");
            first = second;
            second = third;
        }
    }


    //Fibonacci using recursion
    static int fibonacciRecursion(int term){
        if (term == 1){
            return 0;
        }
        if (term == 2){
            return 1;
        }
        return fibonacciRecursion(term - 2) + fibonacciRecursion(term - 1);
    }
}
