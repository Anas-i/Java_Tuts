import java.util.Scanner;

public class ExitOnKeyword {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("welcome to exit on keyword loop.");
        System.out.print("Please , set a keyword: ");
        String setKeyword = input.next();


        String enteredKeyword;
        while(true){
            System.out.print("Enter your command: ");
            enteredKeyword = input.next();
            if (enteredKeyword.equalsIgnoreCase(setKeyword)){
                break;
            }
        }
        System.out.println("You have successfully exited.");
    }
}
