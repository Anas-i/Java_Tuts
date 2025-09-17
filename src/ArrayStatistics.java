public class ArrayStatistics {
    public static void main(String[] args) {

        System.out.println("Welcome to Array Statistics");
        int arrayLength = Utility.inputAnInteger("Enter the number of elements in the array: ");
        int [] arrNumbers = Utility.inputIntArray(arrayLength);

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int sum =0;
        float average;

        for (int number: arrNumbers){
            if (number>max){
                max = number;
            }
            if (number<min){
                min = number;
            }
            sum+=number;
        }
        average= ((float) sum /arrNumbers.length);
        System.out.println("The maximum number in the array is " + max);
        System.out.println("The minimum number in the array is " + min);
        System.out.println("The sum of numbers in the array is " + sum);
        System.out.println("The average of numbers in the array is " + average);
    }
}
