public class RotateClockwise {

    public static void display(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void diagonal(int matrix[][]) {
        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {
                if (i == j) {
                    System.out.print(matrix[i][j] + " ");
                } else {
                    System.out.print("- ");
                }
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

    public static void multiply(int A[][], int B[][]) {

        int C[][] = new int[A.length][A.length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A.length; j++) {
                C[i][j] = 0;

                for (int k = 0; k < A.length; k++) {
                    C[i][j] = C[i][j] + A[i][k] * B[k][j];
                }
            }
        }
        display(C);
    }

    public static void rowWiseMax(int matrix[][]) {

        int max;
        for (int i = 0; i < matrix.length; i++) {
            max = matrix[i][0];
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
            System.out.println("Row: " + (i + 1) + " maximum data = " + max);
        }

    }

    public static void reverseRow(int arr[]){
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void rotateClockwise(int matrix[][]) {
        /*
         *  1 4 7 
            2 5 8
            3 6 9 ->transpose

            {{1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}}->matrix

            7, 4, 1
            8, 5, 2
            9, 6, 3->output
         */
        for (int i = 0; i < matrix.length; i++) {

            for (int j = i + 1; j < matrix[i].length; j++) {
                int temp = matrix[j][i];
                matrix[j][i] = matrix[i][j];
                matrix[i][j] = temp;
            }

        }

        for(int i = 0; i < matrix.length; i++){
            reverseRow(matrix[i]);
        }

        display(matrix);
        
    }

    public static void main(String[] args) {
        /*Jagged array */
        int A[][] = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}

        };
        //After 90 degree clockwise rotate.
        rotateClockwise(A);
    }
}
