public class ArrayRotation {

    public static void rotateArray(int[] arr, int k) {
        if (arr == null || arr.length == 0 || k < 0) {
            return;
        }

        int n = arr.length;
        k = k % n; // Handle cases where k > n

        // Create a temporary array to store the rotated elements
        int[] temp = new int[n];

        // Copy the last k elements to the beginning of the temp array
        for (int i = 0; i < k; i++) {
            temp[i] = arr[n - k + i];
        }

        // Copy the remaining elements to the temp array
        for (int i = 0; i < n - k; i++) {
            temp[k + i] = arr[i];
        }

        // Copy the rotated elements back to the original array
        System.arraycopy(temp, 0, arr, 0, n);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        int k = 3;

        System.out.println("Original array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        rotateArray(arr, k);

        System.out.println("Rotated array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}