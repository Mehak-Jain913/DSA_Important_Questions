public class Transpose{
    public static void main(String[] args) {
        int[][] matrix={
            {1,2,3,4},
            {5,6,7,8},
            {9,0,1,2},
            {1,4,5,6}
        };
        System.out.println("The Transpose of a Matrix: ");
       for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[j][i] + " ");
            }
        System.out.println();
       }
    }
}