public class SumOfOdd {
    public static void main(String[] args) {
        System.out.println("Welcome to sum of Odd Numbers");
//        int number = Utility.input();
//        int sum = sumOfOdd(number);
//        System.out.println("Sum of the numbers from 1 to " + number + " is " + sum);
        System.out.println("Sum of the numbers is " + sumOfOdd(Utility.inputAnInteger()));

    }
    public static int sumOfOdd(int number){
        int sum = 0;
        for (int i = 0; i <= number; i++) {
            if (i%2 != 0)
                sum += i;
        }
        return sum;
    }
}
