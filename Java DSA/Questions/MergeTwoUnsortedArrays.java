public class MergeTwoUnsortedArrays {
    public static void main(String[] args) {
        int[] arr1 = { 4, 1, 3, 5, 6 };
        int[] arr2 = { 6, 5, 2 };

        int n1 = arr1.length;
        int n2 = arr2.length;

        int[] mergedArray = new int[n1 + n2];

        // Copy elements from first array
        // i = 0 , 1 , 2 ->mergedArray[i]
        for (int i = 0; i < n1; i++) {
            mergedArray[i] = arr1[i];
        }

        // Copy elements from second array
        // i = 3 , 4 , 5 ->mergedArray[n1 + j]
        for (int j = 0; j < n2; j++) {
            mergedArray[n1 + j] = arr2[j];
        }

        // Print merged array
        System.out.print("Merged Array: ");
        for (int num : mergedArray) {
            System.out.print(num + " ");
        }
    }
}
