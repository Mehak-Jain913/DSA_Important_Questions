//4.  WAP to check if a given square matrix is symmetric 
//matrix[i][j] == matrix[j][i]->Symmetric Matrix.
//transpose of A is -A->Skew Matrix Matrix.
//diagonal elements non zero remaining zero->Diagonal Matrix.

public class SymmetricMatrixCheck {

    public static boolean isSymmetric(int[][] matrix) {
        int n = matrix.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j] != matrix[j][i]) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {2, 4, 5},
            {3, 5, 6}
        };

        if (isSymmetric(matrix)) {
            System.out.println("Matrix is symmetric.");
        } else {
            System.out.println("Matrix is not symmetric.");
        }
    }
}

