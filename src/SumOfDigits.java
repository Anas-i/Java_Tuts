public class SumOfDigits {
    public static void main(String[] args) {
        int num = Utility.inputAnInteger();
        int sum = sumOfDigits(num);
        System.out.println("Sum of the digits of the number is " + sum);

    }
    public static int sumOfDigits(int number){
        int sum = 0;
        while (number>0){
            sum += (number % 10);
            number = number / 10;
        }
        return sum;
    }
}
