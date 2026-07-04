import java.util.Arrays;

public class QuickSort {

    public static void printArray(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static int partition(int arr[], int low, int high) {
        int pivot = arr[high]; // pivot
        int i = (low - 1);
        for (int j = low; j <= high - 1; j++) {
            // If current element is smaller than or equal to pivot
            if (arr[j] <= pivot) {
                i++;
                // swap arr[i] and arr[j]
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            // Recursively sort elements before partition and after partition
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static void main(String[] args) {
        int arr[] = { 10, 7, 8, 9, 1, 5, 5, 2, 3, 4, 6, 11, 12, 13, 14, 15 };
        int n = arr.length;
        System.out.println("Unsorted array: ");
        printArray(arr);
        quickSort(arr, 0, n - 1);
        System.out.println("Sorted array: ");
        printArray(arr);
        System.out.println("Sorted Array in String Format: " + Arrays.toString(arr));

        System.out.println("--------------------------------------------------");
        // Explanation of QuickSort algorithm

        System.out.println("QuickSort Algorithm Explanation:");
        System.out.println("Time Complexity: O(n log n) on average, O(n^2) in the worst case");
        System.out.println("Space Complexity: O(log n) for the recursive stack space");
        System.out.println("Stable: No, QuickSort is not a stable sorting algorithm");
        System.out.println("In-place: Yes, QuickSort is an in-place sorting algorithm");
        System.out.println("Best Case: O(n log n) when the pivot divides the array into two equal halves");
        System.out.println("Worst Case: O(n^2) when the pivot is the smallest or largest element repeatedly");
        System.out.println("Average Case: O(n log n) when the pivot divides the array into two unequal halves");
        System.out.println(
                "Applications: Used in various applications like sorting large datasets, in-place sorting, and as a subroutine in other algorithms.");
        System.out.println(
                "Variants: There are several variants of QuickSort, including randomized QuickSort and three-way partitioning QuickSort.");
        System.out.println(
                "Comparison with other algorithms: QuickSort is generally faster than other O(n log n) algorithms like MergeSort and HeapSort for average cases, but it can degrade to O(n^2) in the worst case.");
        System.out.println(
                "Stability: QuickSort is not a stable sort, meaning that it does not preserve the relative order of equal elements.");
        System.out.println(
                "In-place: Yes, QuickSort is an in-place sorting algorithm, meaning it requires only a small, constant amount of additional storage space.");
        System.out.println(
                "Recursion: QuickSort uses recursion to sort the subarrays, which can lead to stack overflow for very large arrays if not implemented with tail recursion.");
        System.out.println(
                "Tail Recursion: QuickSort can be optimized using tail recursion to reduce the stack space used during the recursive calls.");
        System.out.println(
                "Iterative QuickSort: An iterative version of QuickSort can be implemented using a stack to avoid recursion.");
        System.out.println(
                "Randomized QuickSort: Randomized QuickSort selects a random pivot to improve performance on average and reduce the chance of worst-case scenarios.");
        System.out.println(
                "Three-way partitioning: This variant of QuickSort is useful for sorting arrays with many duplicate elements, as it partitions the array into three parts: less than, equal to, and greater than the pivot.");
        System.out.println(
                "Hybrid QuickSort: Combines QuickSort with other sorting algorithms like Insertion Sort for small subarrays to improve performance.");
        System.out.println(
                "Parallel QuickSort: Can be implemented to sort large arrays in parallel, taking advantage of multi-core processors.");
        System.out.println(
                "Memory Usage: QuickSort is generally more memory-efficient than MergeSort, as it does not require additional arrays for merging.");
    }
}