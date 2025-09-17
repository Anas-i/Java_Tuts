public class Concatenate {
    public static void main(String[] args) {
        System.out.println("Welcome to concatenate two strings and print in Uppercase.");
        String strFirst = Utility.inputAnString("Enter first word: ");
        String strSecond = Utility.inputAnString("Enter second word: ");

        //Using concat method
        System.out.println(strFirst.concat(" ").concat(strSecond).toUpperCase());


        //Using string builder method (Can't convert to Uppercase)
        StringBuilder sb = new StringBuilder();
        sb.append(strFirst).append(" ").append(strSecond);
        System.out.println(sb);

    }
}
