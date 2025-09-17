import java.util.Scanner;

public class ArraySearch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Element search in an Array");
        int arrayLength = Utility.inputAnInteger("Enter the number of elements in the Array: ");
        int[] arr = Utility.inputIntArray(arrayLength);
        System.out.print("Enter the element you want to search in array: ");
        int elementToSearch = input.nextInt();
        boolean isElementPresent = searchArray(arr , elementToSearch);

        if (isElementPresent){
            System.out.println("Element is present in the array");
        }
        else {
            System.out.println("Element is not present in the array");
        }
    }


    public static boolean searchArray(int[] arr, int elementToSearch) {
        for (int element : arr) {
            if (element == elementToSearch){
                return true;
            }
        }
        return false;
    }
}
