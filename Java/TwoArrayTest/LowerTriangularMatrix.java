/*
 * 3. WAP to print lower triangular matrix from a given square matrix.

Input : matrix[3][3] = 
{
                       1 2 3
                       4 5 6
                       7 8 9
}
Output :
        1 0 0         
        4 5 0                
        7 8 9         
 */

public class LowerTriangularMatrix {

    public static void printLowerTriangular(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j > i) {
                    System.out.print(0 + " ");
                } else {
                    System.out.print(matrix[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Lower triangular matrix:");
        printLowerTriangular(matrix);
    }
}

