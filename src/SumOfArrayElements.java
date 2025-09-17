import java.util.Scanner;

public class SumOfArrayElements {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Array Sum");
        System.out.print("Enter the number of elements in the Array: ");
        int arrayLength = input.nextInt();
        int[] arr = inputInArray(arrayLength);
        int sumOfArray = sumOfArray(arr);

        float avg = (float)  sumOfArray/arrayLength;

        System.out.println("Sum of the array is " + sumOfArray);
        System.out.println("Average of the array is " + avg);
    }

    //Taking inputs in the array
    public static int[] inputInArray(int arrayLength){
        int [] arr = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            System.out.print("Enter the element: ");
            Scanner input = new Scanner(System.in);
            arr[i] = input.nextInt();
        }
        return arr;
    }

    //Calculating sum of the elements in the array
    public static int sumOfArray(int [] arr) {
        int sumOfArray = 0;
        for (int elements : arr) {
            sumOfArray += elements;
        }
        return sumOfArray;
    }
}
