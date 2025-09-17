import java.util.Scanner;

public class ElementCountInArray {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Element Count in an Array.");
        System.out.print("Enter the number of elements in the Array: ");
        int arrayLength = input.nextInt();
        int[] arr = inputsInArray(arrayLength);
        System.out.print("Enter the element you want to find in array: ");
        int desiredElement = input.nextInt();
        int elementCount = findElement(arr, arrayLength, desiredElement);

        System.out.printf("No of times, %d is present in the array is %d%n", desiredElement, elementCount);

    }


    //Taking inputs in the array
    public static int[] inputsInArray(int arrayLength) {
        int[] arr = new int[arrayLength];
        for (int i = 0; i < arrayLength; i++) {
            System.out.printf("Enter the element[%d]: ", i+1);
            Scanner input = new Scanner(System.in);
            arr[i] = input.nextInt();
        }
        return arr;
    }


    //Find the number of times the desired element is present in the array
    public static int findElement(int[] arr, int arrayLength, int desiredElement) {
        int elementCount = 0;
        int i = 0;
        while (i < arrayLength) {
            if (arr[i] == desiredElement) {
                elementCount++;
            }
            i++;
        }
        return elementCount;
    }

}
