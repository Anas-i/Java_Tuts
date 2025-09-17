public class ReverseTheDigits {
    public static void main(String[] args) {
        int number = Utility.inputAnInteger();

        System.out.println("The reversed number is " + reverseTheDigits(number));

    }
    public static int reverseTheDigits(int number){
        int reversed = 0;
        while(number > 0){
            reversed = (reversed * 10) + (number % 10);
            number /= 10;
        }
        return reversed;
    }
}
