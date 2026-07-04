public class QuickSortFirstPivot {

    // Function to perform Quick Sort
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            // Find the partition index using first element as pivot
            int pi = partition(arr, low, high);

            // Recursively sort elements before and after partition
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    // Function to partition the array using first element as pivot
    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[low]; // First element as pivot
        int i = low + 1;
        int j = high;

        while (i <= j) {
            // Find element greater than pivot
            while (i <= high && arr[i] <= pivot) {
                i++;
            }
            // Find element smaller than pivot
            while (j >= low && arr[j] > pivot) {
                j--;
            }
            // Swap elements at i and j if needed
            if (i < j) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        // Swap pivot with arr[j]
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        // Return the pivot index
        return j;
    }

    // Function to print the array
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Main method to test the code
    public static void main(String[] args) {
        int[] arr = { 10, 7, 8, 9, 1, 5 };
        int n = arr.length;

        System.out.println("Original array:");
        printArray(arr);

        quickSort(arr, 0, n - 1);

        System.out.println("Sorted array:");
        printArray(arr);
    }
}

