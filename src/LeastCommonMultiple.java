public class LeastCommonMultiple {
    public static void main(String[] args) {
        int firstNumber = Utility.inputAnInteger();
        int secondNumber = Utility.inputAnInteger();
        int lcm = leastCommonMultiple(firstNumber, secondNumber);
        System.out.printf("Lowest common multiple of %d and %d = %d%n", firstNumber, secondNumber, lcm);

    }
    public static int leastCommonMultiple(int firstNum , int secondNum){
        for (int i = Math.max(firstNum, secondNum); i <= (firstNum*secondNum) ; i++) {
            if ((i % firstNum == 0) && (i % secondNum == 0)){
                return i;
            }
        }
        return 0;
    }
}
