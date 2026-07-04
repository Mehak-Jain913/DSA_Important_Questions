public class Demo {

    // public static void main(String[] args) {
    // // 2D-array is also called Matrix
    // /* Jagged array ->It is flexible ,, Coulums and rows are not same in number*/
    // int matrix[][] = {
    // { 1, 2, 3, 4, 5 },
    // { 4, 5, 6, 8, 9},
    // { 7, 8, 7, 6, 5 },
    // { 7, 8, 4, 3 ,8},
    // { 7, 8, 4, 3, 7}
    // };
    // int sum = 0;
    // int count = 0;
    // for (int i = 0; i < matrix.length; i++) {

    // for (int j = 0; j < matrix[i].length; j++) {
    // System.out.print(matrix[i][j] + " ");
    // sum += matrix[i][j];
    // count++;
    // }
    // System.out.println();
    // }
    // System.out.println("Sum = "+sum);
    // System.out.println("Average = "+sum / count);
    // }

    public static void display(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void sumAndAvg(int matrix[][]) {
        int sum = 0;
        int count = 0;

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                sum += matrix[i][j];
                count++;
            }

        }

        System.out.println("Sum = " + sum);
        System.out.println("Avg = " + sum / count);
    }

    public static void maxandmin(int matrix[][]) {
        int max = 0;
        int min = 0;

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                if (max < matrix[i][j]) {
                    max = matrix[i][j];
                }
                if (min > matrix[i][j]) {
                    min = matrix[i][j];
                }
            }
        }
        System.out.println("max= " + max);
        System.out.println("min= " + min);
    }

    public static void diagonal(int matrix[][]) {

        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                if (i == j) {
                    System.out.print(matrix[i][j]);
                } else {
                    System.out.print("-");
                }
            }
            System.out.println();
        }
    }
    // In Square Matrix

    public static void main(String[] args) {
        int matrix[][] = {
                { 1, 2, 3, 4, 5 },
                { 4, 5, 6, 7, 8 },
                { 7, 8, 5, 4, 3 },
                { 7, 8, 4, 3, 1 },
                { 7, 8, 4, 3, 7 }
        };

        display(matrix);
        sumAndAvg(matrix);
        maxandmin(matrix);
        diagonal(matrix);
    }
}
