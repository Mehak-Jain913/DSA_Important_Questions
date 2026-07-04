// Question 2. Write down the code to delete middle element of given array.
public class DeleteMiddleElement {
    public static int[] deleteMiddle(int[] arr) {
        int n = arr.length;

        // Corner case: if array is empty or has only one element
        if (n == 0 || n == 1) {
            return new int[0];
        }

        int mid = n / 2; 
        int[] result = new int[n - 1];
        int j = 0;

        // Copy all elements except the middle one
        for (int i = 0; i < n; i++) {
            if (i == mid)
                continue;
            result[j++] = arr[i];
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

    // Main method
    public static void main(String[] args) {
        int[] arr = { 10, 20, 30, 40, 50 };

        System.out.println("Original Array:");
        printArray(arr);

        int[] newArr = deleteMiddle(arr);//deleteMiddle is must be a array

        System.out.println("Array after deleting middle element:");
        printArray(newArr);
    }
}
