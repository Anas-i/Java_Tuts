import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Factorial");
        System.out.print("Please, enter a number for factorial: ");
        int number = input.nextInt();

        //With While loop method
        long factorial = factorialWhile(number);
        System.out.println("The factorial of " + number + " = " + factorial);

        //With Do-while loop method
        System.out.println("The factorial of " + number + " = " + factorialDoWhile(number));

        //With recursion  method
        System.out.println("The factorial of " + number + " = " + factorialRecursion(number));
    }

    public static long factorialWhile(int numberForFactorial) {
        //Factorial with while loop
        long factorial = 1;
        int i = 1;
        while (i <= numberForFactorial) {
            factorial *= i;
            i++;
        }
        return factorial;
    }

    public static long factorialDoWhile(int numberForFactorial) {
        //Factorial with while loop
        long factorial = 1;
        int i = 1;
        do {
            factorial *= i;
            i++;
        }
        while (i <= numberForFactorial);
        return factorial;
    }

    public static long factorialRecursion(int numberForFactorial){
        //Factorial with recursion method
        if (numberForFactorial == 1){
            return 1;
        }
        long factorial = numberForFactorial * factorialRecursion(numberForFactorial - 1);
        return factorial;
    }
}
