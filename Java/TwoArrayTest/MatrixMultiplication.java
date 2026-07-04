public class MatrixMultiplication {

    public static int[][] multiplyMatrices(int[][] A, int[][] B) {
        int m = A.length;         // Number of rows in A
        int n = A[0].length;      // Number of columns in A (and rows in B)
        int p = B[0].length;      // Number of columns in B

        int[][] result = new int[m][p];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < p; j++) {
                result[i][j] = 0;
                for (int k = 0; k < n; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }

        return result;
    }

    // Utility function to print matrix
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] A = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int[][] B = {
            {7, 8},
            {9, 10},
            {11, 12}
        };

        // Check if multiplication is possible
        if (A[0].length != B.length) {
            System.out.println("Matrix multiplication not possible (columns of A != rows of B).");
            return;
        }

        int[][] result = multiplyMatrices(A, B);

        System.out.println("Resultant Matrix:");
        printMatrix(result);
    }
}

