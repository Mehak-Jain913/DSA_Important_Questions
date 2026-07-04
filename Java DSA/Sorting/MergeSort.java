public class MergeSort {

    // Merges two sorted arrays into the original arr[]
    public static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;

        // Compare and merge
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }

        // Copy leftover elements from left[]
        while (i < left.length) {
            arr[k++] = left[i++];
        }

        // Copy leftover elements from right[]
        while (j < right.length) {
            arr[k++] = right[j++];
        }
    }

    // Divide the array into halves and sort recursively
    public static void divide(int[] arr) {
        if (arr.length < 2) {
            return;
        }

        int mid = arr.length / 2;

        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];

        // Copy left part
        for (int i = 0; i < mid; i++) {
            left[i] = arr[i];
        }

        // Copy right part
        for (int i = 0; i < right.length; i++) {
            right[i] = arr[mid + i];
        }

        // Recursively sort halves
        divide(left);
        divide(right);

        // Merge the sorted halves back into arr
        merge(arr, left, right);
    }

    public static void main(String[] args) {
        int[] arr = { 1, 5, 3, 2, 9, 6 };

        divide(arr);

        System.out.print("Sorted Array: ");
        for (int element : arr) {
            System.out.print(element + " ");
        }
    }
}
