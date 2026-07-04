public class MaxInRows {
    public static void main(String[] args) {
        int[][] matrix = {
            {5, 2, 9},
            {1, 6, 7},
            {4, 8, 3}
        };

        for (int i = 0; i < matrix.length; i++) {
            int max = matrix[i][0];
            for (int j = 1; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            System.out.println("Max in row " + i + ": " + max);
        }
    }
}