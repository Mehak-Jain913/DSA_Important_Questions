// Question 6. WAP to delete duplicate elements from a sorted array in O(n) time.
public class RemoveDuplicatesSortedArray {

    public static int[] removeDuplicates(int[] arr) {
        int n = arr.length;
        if (n == 0 || n == 1) {
            return arr;
        }

        // Temporary array to store unique elements
        int[] temp = new int[n];
        int j = 0;

        // Traverse the array
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                temp[j++] = arr[i];
            }
        }
        // Store the last element
        temp[j++] = arr[n - 1];

        // Create a new array of correct size
        int[] result = new int[j];
        for (int i = 0; i < j; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    // Utility function to print array
    public static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 20, 30, 30, 30, 40};

        System.out.println("Original sorted array:");
        printArray(arr);

        int[] uniqueArr = removeDuplicates(arr);

        System.out.println("Array after removing duplicates:");
        printArray(uniqueArr);
    }
}
