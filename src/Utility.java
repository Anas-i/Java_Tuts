import java.util.Scanner;

public class Utility {


    public static int inputAnInteger(){
        System.out.print("Please, enter a number: ");
        Scanner input = new Scanner(System.in);
        return input.nextInt();
    }


    public static int inputAnInteger(String inputMessage){
        System.out.print(inputMessage);
        Scanner input = new Scanner(System.in);
        return input.nextInt();
    }


    public static String inputAnString(String inputMessage){
        System.out.print(inputMessage);
        Scanner input = new Scanner(System.in);
        return input.nextLine();
    }


    public static int[] inputIntArray(int arrayLength){
        Scanner input = new Scanner(System.in);
        int[] arr = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            System.out.printf("Enter the element[%d]: ", i+1);
            arr[i] = input.nextInt();
        }
        return arr;
    }


    public static int reverseNumber(int number){
        int reversedNumber = 0;
        while (number > 0){
            reversedNumber = (reversedNumber * 10) + (number % 10);
            number /= 10;
        }
        return reversedNumber;
    }


    public static void displayArray(int[] arr){
        for (int element : arr){
            System.out.print(element + " ");
        }
        System.out.println();
    }


}
