public class AbsoluteValueTernary {
    public static void main(String[] args) {
        System.out.println("Welcome to Absolute value of a number using ternary");
        int num = Utility.inputAnInteger();
        int abs = (num > 0) ? num : - num;
        System.out.println("Absolute value of your umber is: " + abs);
    }
}
