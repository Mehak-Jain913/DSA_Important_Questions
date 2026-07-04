// Question 4. WAP to find position of an element to be inserted in a sorted array.
public class InsertPosition {

    public static int findInsertPosition(int[] arr, int target) {
        int low = 0, high = arr.length - 1;
        int ans = arr.length; // Default: insert at the end

        while (low <= high) {
            int mid = low + (high - low) / 2;//Accurate Formula
            if (arr[mid] >= target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    // Utility function to print array
    public static void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int target = 35;

        System.out.println("Original sorted array:");
        printArray(arr);

        int position = findInsertPosition(arr, target);
        System.out.println("Element " + target + " should be inserted at index: " + position);
    }
}
