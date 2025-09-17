public class LoginSimulationIncomp {
    public static void main(String[] args) {

        //Login Simulation
        System.out.println("Welcome to login simulation.");
        String setPassword = Utility.inputAnString("Please, set a password: ");
        String enteredPassword;

        int attemptCount = 1;
        do {
            enteredPassword = Utility.inputAnString("Enter your password: ");
            attemptCount++;
        }while (setPassword != enteredPassword);
        if (enteredPassword == setPassword)System.out.println("Welcome to your Account!");



        /*String password = "Hello_Password";
        for (int i=1; i<=3; i++){
            enteredPassword = Utility.inputAnString("Enter your password to login: ");
            if (password.equals(enteredPassword)){
                System.out.println("Welcome, you are now logged in!");
                break;
            }
            else {
                System.out.printf("Wrong Password! %d attempts left.%n" , 3-i);
                if (i==3){
                    System.err.println("Account Locked");
                }
            }
        }
*/
    }
}
