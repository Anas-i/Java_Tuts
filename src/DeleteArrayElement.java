import java.util.Scanner;

public class DeleteArrayElement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Array Deletion\n");
        int arrayLength = Utility.inputAnInteger("Enter the number of elements in the array: ");
        int [] arrNumbers = Utility.inputIntArray(arrayLength);
        System.out.print("Enter the element you want to delete in the array: ");
        int elementToDelete = input.nextInt();

        int [] newArr = modifiedArray(arrNumbers , elementToDelete);

        Utility.displayArray(newArr);

    }

    public static int elementCount(int[] arr, int desiredElement) {
        int elementCount = 0;
        int i = 0;
        while (i < arr.length) {
            if (arr[i] == desiredElement) {
                elementCount++;
            }
            i++;
        }
        return elementCount;
    }


    public static int[] modifiedArray(int[] numArr ,int elementToDelete){
        int elementCount = elementCount(numArr , elementToDelete);
        if (elementCount == 0){
            return numArr;
        }
        int [] newArr = new int[numArr.length - elementCount];
        int j = 0;
        for ( int i = 0; i < numArr.length; i++){
            if (numArr[i] != elementToDelete){
                newArr[j] = numArr[i];
                j++;
            }
        }
        return newArr;
    }
}
