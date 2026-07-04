// TC=O(n) , SC=O(n) 
import java.util.Arrays;
public class DeleteDupSA {
    public static void main(String[] args) {
        // int arr[] = { 1, 1, 5, 2, 3, 2, 3, 5 };
        int arr[] = { 1, 9, 8, 4, 1, 5, 2, 3, 2, 3, 5 };
        System.out.println("Array: " + Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
        int data = arr[0];
        int n = count(arr, data);
        System.out.println("The count of elements without counting Duplicates: " + n);
        int resultant[] = result(arr, data, n);
        System.out.println("Final Array :" + Arrays.toString(resultant));
        ;
    }

    public static int count(int arr[], int data) {
        int fre = 1;
        for (int i = 1; i < arr.length; i++) {
            if (data == arr[i]) {
                continue;
            } else {
                fre++;
                data = arr[i];
            }
        }
        return fre;
    }

    public static int[] result(int arr[], int data, int n) {
        int fre = 0;
        int[] arru = new int[n];
        arru[fre] = data;
        for (int i = 0; i < arr.length; i++) {
            if (data == arr[i]) {
                continue;
            } else {
                fre++;
                arru[fre] = arr[i];
                data = arr[i];
            }
        }
        return arru;
    }
}
