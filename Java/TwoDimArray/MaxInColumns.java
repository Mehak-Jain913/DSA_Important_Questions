public class MaxInColumns {
    public static void main(String[] args) {
        int[][] matrix = {
            {5, 2, 9},
            {1, 6, 7},
            {4, 8, 3}
        };

        int cols = matrix[0].length;

        for (int j = 0; j < cols; j++) {
            int max = matrix[0][j];
            for (int i = 1; i < matrix.length; i++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            System.out.println("Max in column " + j + ": " + max);
        }
    }
}
