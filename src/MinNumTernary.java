public class MinNumTernary {
    public static void main(String[] args) {
        System.out.println("Welcome to minimum number finder using Ternary");
        int firstNum = Utility.inputAnInteger();
        int secondNum = Utility.inputAnInteger();
        int minNum = minOfTwoNumbersTernary(firstNum, secondNum);
        System.out.println("Minimum number is: " + minNum);

    }
    public static int minOfTwoNumbersTernary(int firstNum , int secondNumber){
        return ((firstNum < secondNumber) ? firstNum : secondNumber);
    }
}
