
import java.util.*;
import java.util.Arrays;
public class RotateArrayPortions {
    public static void main(String[] args) {
        Scanner d=new Scanner(System.in);
        System.out.print("Enter Array portion length: ");
        int num=d.nextInt();
       
        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int n = arr.length;
        System.out.println(Arrays.toString(arr));
        rotate(arr, num, n);
        System.out.println(Arrays.toString(arr));
        d.close();
    }

    public static void swap(int arr[], int low, int high) {
        while (low < high) {
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
        }
    }

    public static void rotate(int arr[], int num, int n) {
        int high = 0;
        while (high < n) {
            int i = 0;
            int j = 1;
            int low = i * num;
            high = (j * num) - 1;
            swap(arr, low, high);
            i++;
            j++;
        }
    }
}