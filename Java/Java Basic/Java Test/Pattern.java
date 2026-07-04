/*  
 * WAP to print following pattern:
1
3 2
4 5 6
 */

public class Pattern {
    public static void main(String[] args) {
        int[][] array = { { 1 }, { 3, 2 }, { 4, 5, 6 } };
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            System.out.println();
        }
    }
}
