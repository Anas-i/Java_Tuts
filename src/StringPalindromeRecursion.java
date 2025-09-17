import java.util.Scanner;

public class StringPalindromeRecursion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Palindrome Checker");
        System.out.print("Enter the string to be checked: ");
        String str = input.next();
        System.out.println("Your string is "
                + ((isStringPalindrome(str) ? "Palindrome"
                : "Not Palindrome")));


    }
    static boolean isStringPalindrome(String word){
        if (word.length() <= 1){
            return true;
        }
        int lastPos = word.length() - 1;
        if (word.charAt(0) != word.charAt(lastPos)){
            return false;
        }
        String newWord = word.substring(1, lastPos);
        return isStringPalindrome(newWord);
    }
}
