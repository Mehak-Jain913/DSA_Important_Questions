import java.util.Arrays;

public class CountingFEA {
    public static void main(String[] args) {
        int arr[] = { 1, 1, 5, 2, 3, 2, 3, 5 };
        System.out.println("Array: " + Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
        Counting(arr);
    }

    public static void Counting(int arr[]) {
        int data = arr[0];
        int fre = 1;
        for (int i = 1; i < arr.length; i++) {
            if (data == arr[i]) {
                fre++;
                System.out.println("The Frequency of " + arr[i] + " is " + fre);
            } else {
                data = arr[i];
                fre = 1;
            }
        }
    }
}
