public class NumberGuesser {

    int randomNumber;
    NumberGuesser(){
        randomNumber =  (int) Math.ceil((Math.random() *100));
    }

    int guess(int guessedNumber){
        return guessedNumber - randomNumber;
    }

    public static void main(String[] args) {
        NumberGuesser guessGame = new NumberGuesser();
        System.out.println("Welcome to number guesser.");
        System.out.println(guessGame.randomNumber);

        int guessedNumber;
        int result;

        do {
            guessedNumber = Utility.inputAnInteger("Please, guess a number between 1 to 100: ");
            result = guessGame.guess(guessedNumber);
            if (result > 0){
                System.out.println("Guess Smaller.");
            }
            else if (result < 0){
                System.out.println("Guess Higher.");
            }
        }while (guessedNumber != guessGame.randomNumber);
        System.out.println("Congratulations! You have guessed the correct number.");

    }
}
