import java.util.Arrays;
import java.util.Scanner;

public class PortionRotate {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14 };
        System.out.print("Enter Portion length: ");
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        reverse(arr, k);
        sc.close();
    }

    public static void reverse(int[] arr, int k) {
        for (int n = 0; n < (arr.length / k) + 1; n++) {
            int p = n * k;
            int k1 = p + (k - 1);
            for (int i = p; i < k1; i++) {
                if (k1 < arr.length) {

                    int temp = arr[i];
                    arr[i] = arr[k1];
                    arr[k1] = temp;
                    k1--;
                } else {
                    i--;
                    k1--;
                }
            }
        }
        System.out.println("The Resultant Array : "+Arrays.toString(arr));
    }
}
