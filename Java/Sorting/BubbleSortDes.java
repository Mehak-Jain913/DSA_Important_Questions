import java.util.Arrays;

public class BubbleSortDes {
    public static void main(String[] args) {
        int arr[] = { 7, 5, 3, 1, 0, 8, 11, 19 };
        System.out.println("The Array After Sorting According to Descending Order is: ");
        sort(arr);
    }

    public static void sort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j + 1];
                    arr[j + 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}