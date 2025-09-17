public class IsArraySorted {
    public static void main(String[] args) {

        System.out.println("Welcome to Array Sort checker");
        int arrayLength = Utility.inputAnInteger("Enter the number of elements in the array: ");
        int [] arrNumbers = Utility.inputIntArray(arrayLength);
        if (isAscending(arrNumbers) || isDescending(arrNumbers)){
            System.out.println("Array is sorted");
        }
        else {
            System.out.println("Array is not sorted");
        }
    }

    public static boolean isAscending(int[] arr){
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i+1]){
                return false;
            }
        }
        return true;
    }

    public static boolean isDescending(int[] arr){
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] < arr[i+1]){
                return false;
            }
        }
        return true;
    }
}
