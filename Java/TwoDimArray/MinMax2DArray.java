public class MinMax2DArray {
    public static void main(String[] args) {
        int[][] matrix = {
            {5, 2, 9},
            {1, 6, 7},
            {4, 8, 3}
        };

        int max = matrix[0][0];
        int min = matrix[0][0];

        for (int[] row : matrix) {
            for (int value : row) {
                if (value > max) max = value;
                if (value < min) min = value;
            }
        }

        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}

