public class MultiplicationTable {
    public static void main(String[] args) {
        int num = Utility.inputAnInteger();
        multiplicationTable(num);

    }
    public static void multiplicationTable(int number){
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d%n" , number, i, number*i);
        }
    }
}
