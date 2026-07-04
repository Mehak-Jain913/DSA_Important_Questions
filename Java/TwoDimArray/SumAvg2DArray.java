public class SumAvg2DArray {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        };

        int sum = 0, count = 0;

        for (int[] row : matrix) {
            for (int val : row) {
                sum += val;
                count++;
            }
        }

        double average = (double) sum / count;

        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);
    }
}

