public class MethodOverloadCalculator {
    public static void main(String[] args) {

        System.out.println("Two integers: " + add(2,5));
        System.out.println("Three integers: " + add(2,5, 55));
        System.out.println("Two double: " + add(7.5 , 22.9));
    }

    public static int add(int a, int b){
        return a+b;
    }
    public static int add(int a, int b, int c){
        return a+b+c;
    }
    public static double add(double a , double b){
        return a + b;
    }
}
