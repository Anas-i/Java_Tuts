import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Choose your mode of operation %n (+) for Addition %n (-) for Subtraction %n (*) for Multiplication %n (/) for Division");
        char operation = input.next().charAt(0);
        double firstNumber;
        double secondNumber;

        switch (operation){

            case '+' :
                System.out.println("Enter first number");
                firstNumber = input.nextDouble();
                System.out.println("Enter second number");
                secondNumber = input.nextDouble();
                System.out.printf("Sum of %.2f & %.2f = %.2f%n" , firstNumber, secondNumber, firstNumber+secondNumber);
                break;

            case '-' :
                System.out.println("Enter first number");
                firstNumber = input.nextDouble();
                System.out.println("Enter second number");
                secondNumber = input.nextDouble();
                System.out.printf("Difference of %.2f & %.2f = %.2f%n" , firstNumber, secondNumber, firstNumber-secondNumber);
                break;

            case '*' :
                System.out.println("Enter multiplier");
                firstNumber = input.nextDouble();
                System.out.println("Enter multiplicand");
                secondNumber = input.nextDouble();
                System.out.printf("Multiplication of %.2f & %.2f = %.2f%n" , firstNumber, secondNumber, firstNumber*secondNumber);
                break;

            case '/' :
                System.out.println("Enter dividend");
                firstNumber = input.nextDouble();
                System.out.println("Enter divisor");
                secondNumber = input.nextDouble();
                System.out.printf("Division of %.2f & %.2f = %.2f%n" , firstNumber, secondNumber, firstNumber/secondNumber);
                break;

            default:
                System.out.println("Wrong input!");
        }
    }
}
