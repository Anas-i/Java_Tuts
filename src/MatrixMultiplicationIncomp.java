public class MatrixMultiplicationIncomp {
    public static void main(String[] args) {
        /*//Matrix Multiplication
        System.out.print("Enter the number of rows for Matrix A: ");
        int r1 = sc.nextInt();
        System.out.println();
        System.out.print("Enter the number of columns for Matrix A: ");
        int c1 = sc.nextInt();
        System.out.println();
        System.out.print("Enter the number of rows for Matrix B: ");
        int r2 = sc.nextInt();
        System.out.println();
        System.out.print("Enter the number of columns for Matrix B: ");
        int c2 = sc.nextInt();
        System.out.println();

        if(c1 == r2){
            int [][] matrixA = new int[r1][c1];
            int [][] matrixB = new int[r2][c2];
            int [][] resultant = new int[r1][c2];

            System.out.println("Enter elements for Matrix A");
            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c1; j++) {
                    System.out.print("Enter element for [" + (i+1) + "] [" + (j+1) + "] : ");
                    matrixA[i][j] = sc.nextInt();
                    System.out.println();
                }
            }

            System.out.println("Enter elements for Matrix B");
            for (int i = 0; i < r2; i++) {
                for (int j = 0; j < c2; j++) {
                    System.out.print("Enter element for [" + (i+1) + "] [" + (j+1) + "] : ");
                    matrixB[i][j] = sc.nextInt();
                    System.out.println();
                }
            }

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {
                    for (int k = 0; k < c1; k++) {
                        resultant[i][j] += matrixA[i][k] * matrixB[k][j];
                    }
                }
            }

            System.out.println("Resultant matrix (A x B):");
            for( int [] row : resultant){
                for( int elements : row){
                    System.out.print(elements + "\t");
                }
                System.out.println();
            }
        }

        else
        {
            System.err.printf("The matrices cannot be multiplied! As Column 1 (%d) is not equal to Row 2 (%d)" , c1, r2);
        }*/
    }
}
