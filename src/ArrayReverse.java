public class ArrayReverse {
    public static void main(String[] args) {

        System.out.println("Welcome to Array Reverse");
        int arraySize = Utility.inputAnInteger("Enter the length of the array: ");
        int [] arr = Utility.inputIntArray(arraySize);
        int newArr[] = reverseArray(arr);
        System.out.print("Your reversed array is: ");
        Utility.displayArray(newArr);


    }
    public static int[] reverseArray( int [] arr){
        for (int i = 0; i < (arr.length / 2); i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }
        return arr;
    }
}
