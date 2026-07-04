public class MatrixZero {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 0, 1},
            {0, 1, 1},
            {1, 1, 1}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;

        boolean[] rowZero = new boolean[rows];
        boolean[] colZero = new boolean[cols];

        // Step 1: Find all zero positions
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (matrix[i][j] == 0) {
                    rowZero[i] = true;
                    colZero[j] = true;
                }
            }
        }

        // Step 2: Set zeros based on marked rows and columns
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (rowZero[i] || colZero[j]) {
                    matrix[i][j] = 0;
                }
            }
        }

        // Print final matrix
        /*
         martrix 1st row in row
         row elements one by one in val , print separated by ,
         matrix 2nd row in row matrix(1d array)
         row elements one by one in val , print separated by ,
         and repeated
         */
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}

