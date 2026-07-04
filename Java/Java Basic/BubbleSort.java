import java.util.*;
import java.util.Arrays;

public class BubbleSort {
    public static void bubbleSort(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter the size of the array:");
        int n = sc.nextInt();
        System.out.println("Enter the elements of the array:");
        int arr[] = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Original array:");
        System.out.println(Arrays.toString(arr));
        System.out.println("Sorted array in ascending order:");
        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));
        sc.close();
    }
}

//sort()->inbuilt function in Java
//MutiDimensional Array ->2D Array->Regular Array , Jagged Array or Irregular Array
                     // ->3D Array
//In Jagged Array, each inner array can have different lengths.