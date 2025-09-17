import java.util.Scanner;

public class SumUptoNumber {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.print("Enter the number of your choice: ");
        int numberForSum = input.nextInt();
        int sum = sumUptoNumber(numberForSum);
        System.out.printf("Sum of the numbers from 1 to %d is %d%n" , numberForSum, sumUptoNumber(numberForSum)); //Direct Method call
        System.out.printf("Sum of the numbers from 1 to %d is %d%n" , numberForSum, sum); //Storing value in an integer

    }

    public static int sumUptoNumber(int number){
        int sum = 0;
        for (int i = 1; i <= number ; i++) {
            sum += i;
        }
        return sum;
    }

}
