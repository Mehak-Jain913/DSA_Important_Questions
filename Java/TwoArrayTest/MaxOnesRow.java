//6. WAP to find row having maximum number of ones in a given square matrix.

public class MaxOnesRow {

    public static int findRowWithMaxOnes(int[][] matrix) {
        int n = matrix.length;
        int maxRow = -1;
        int maxCount = -1;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] == 1) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                maxRow = i;
            }
        }

        return maxRow; // Returns row index (0-based)
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 1, 0},
            {0, 1, 1},
            {1, 1, 1}
        };

        int row = findRowWithMaxOnes(matrix);
        System.out.println("Row with maximum number of 1's: " + row);
    }
}
