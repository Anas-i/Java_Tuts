public class Patterns {
    public static void main(String[] args) {
        int numberOfRows = Utility.inputAnInteger();
        patternRightHalfPyramid(numberOfRows);
        patternReverseRightHalfPyramid(numberOfRows);
        patternLeftHalfPyramid(numberOfRows);
    }

    public static void patternRightHalfPyramid(int numberOfRows){
        for (int i = 0; i < numberOfRows; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void patternReverseRightHalfPyramid(int numberOfRows){
        for (int i = 0; i < numberOfRows; i++) {
            for (int j = 0; j < numberOfRows - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void patternLeftHalfPyramid(int numberOfRows){
        for (int i = 0; i < numberOfRows; i++) {
            for (int j = 0; j < numberOfRows - i -1; j++) {
                System.out.print("  ");
                }
            for (int k = 0; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
