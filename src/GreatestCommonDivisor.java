public class GreatestCommonDivisor {
    public static void main(String[] args) {
        int firstNumber = Utility.inputAnInteger();
        int secondNumber = Utility.inputAnInteger();
        int gcd = greatestCommonDivisor(firstNumber, secondNumber);
        System.out.printf("Greatest Common Divisor of %d and %d = %d%n", firstNumber, secondNumber, gcd);
    }

    public static int greatestCommonDivisor(int firstNumber, int secondNumber){
        int gcd = 1;
        for (int i = 1; i <= Math.min(firstNumber, secondNumber); i++) {
            if (firstNumber % i == 0 && secondNumber % i == 0) {
                gcd = i;
            }
        }
        return gcd;
    }
}
