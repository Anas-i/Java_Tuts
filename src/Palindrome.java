public class Palindrome {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome checker.");
        int number = Utility.inputAnInteger();
        System.out.println("The number is " + (isPalindrome(number) ? "Palindrome" : "not Palindrome"));
    }
    public static boolean isPalindrome(int number){
        if (number == Utility.reverseNumber(number)){
            return true;
        }
        return false;
    }
}
