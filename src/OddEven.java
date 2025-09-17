import java.util.Scanner;

public class OddEven {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number to check whether Even or Odd: ");
        int number = input.nextInt();
        if (number %2 == 0){
            System.out.printf ("%d is an even number %n" , number);
        }
        else {
            System.out.printf ("%d is an odd number %n" , number);
        }
    }
}
