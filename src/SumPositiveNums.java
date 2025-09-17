public class SumPositiveNums {
    public static void main(String[] args) {
        System.out.println("Welcome to sum of positive numbers in an Array");

        int arrSize = Utility.inputAnInteger("Enter the length of the array: ");
        int[] numArr = Utility.inputIntArray(arrSize);

        int sum = 0;

        for (int num : numArr){
            if (num < 0){
                continue;
            }
            sum = sum + num;
        }
        System.out.println("Sum of positive numbers is: " + sum);
    }
}
