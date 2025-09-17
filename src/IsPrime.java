import java.util.Scanner;

public class IsPrime {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Prime Number checker");
        System.out.print("Enter a number to check whether prime ot not: ");
        int number = input.nextInt();

        boolean isPrime = isPrime(number);
        System.out.println("The number is " + (isPrime ? "Prime" : "not Prime") );
    }


    public static boolean isPrime(int number){
        if (number <= 1){
            return false;
        }
        for (int i = 2; i < Math.sqrt(number); i++) {
            if (number % i == 0){
                return false;
            }
        }
        return true;
    }

}
