import java.util.Arrays;
import java.util.Scanner;

public class ArrayReverse {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner item = new Scanner(System.in);
        int n = arr.length;
        System.out.print("Enter Elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = item.nextInt();
        }
        System.out.println("The Elements are: " + Arrays.toString(arr));
        reverse(arr, n);
        System.out.println("The Elements after Reverse are: " + Arrays.toString(arr));
        item.close();
    }
    public static void reverse(int arr[], int n) {
        for (int i = 0; i < n / 2; i++) {
            int firstValue = arr[i];
            int secondValue = arr[n - i - 1];
            arr[i] = secondValue;
            arr[n - i - 1] = firstValue;
        }
    }
}
