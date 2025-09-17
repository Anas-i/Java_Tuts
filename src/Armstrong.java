public class Armstrong {
    public static void main(String[] args) {
        System.out.println("Welcome to Armstrong number checker.\n");
        int number = Utility.inputAnInteger();
        System.out.println("The number is " + (isArmstrong(number) ? "Armstrong" : "not Armstrong"));

    }
    public static boolean isArmstrong(int number){
        int digits = noOfDigits(number);
        int numCopy = number;
        int armstrongSum = 0;
        while (number > 0){
        int lastDigit = number % 10;
        armstrongSum += power(lastDigit, digits);
        number /= 10;
        }
        return  (armstrongSum == numCopy);
    }

    public static int noOfDigits(int number){
        int noOfDigits = 0;
        while (number > 0){
            noOfDigits++;
            number /= 10;
        }
        return noOfDigits;
    }

    public static int power(int number, int exponent){
        int power = 1;
        for (int i = 0; i < exponent; i++) {
            power *= number;
        }
        return power;
    }
}
