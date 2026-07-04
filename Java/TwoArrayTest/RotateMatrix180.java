/*
 * 2. WAP to rotate the given square matrix to 180 degree clockwise. 

For example:
Input: mat[][] = [[1, 2, 3]
                             [4, 5, 6]
                            [7, 8, 9]]
Output: [9, 8, 7]
               [6, 5, 4]
               [3, 2, 1]

 */

public class RotateMatrix180 {

    public static void rotate180(int[][] matrix) {
        int n = matrix.length;

        // First, reverse elements in each row
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n / 2; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[i][n - 1 - j];
                matrix[i][n - 1 - j] = temp;
            }
        }

        // Then, reverse the order of rows
        for (int i = 0; i < n / 2; i++) {
            int[] tempRow = matrix[i];
            matrix[i] = matrix[n - 1 - i];
            matrix[n - 1 - i] = tempRow;
        }
    }

    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] mat = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Original Matrix:");
        printMatrix(mat);

        rotate180(mat);

        System.out.println("Matrix after 180 degree rotation:");
        printMatrix(mat);
    }
}

