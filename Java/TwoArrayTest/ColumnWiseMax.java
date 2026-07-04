//5. WAP to find column wise maximum from a given square matrix.

public class ColumnWiseMax {

    public static void findColumnMax(int[][] matrix) {
        int n = matrix.length; // Number of rows (and columns since square)
        //length is a property of array
        for (int j = 0; j < n; j++) {
            int max = matrix[0][j];
            for (int i = 1; i < n; i++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            System.out.println("Max of column " + j + " = " + max);
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        findColumnMax(matrix);
    }
}

