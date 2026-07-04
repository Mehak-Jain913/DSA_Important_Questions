public class ArrayUnion {

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 5, 6, 7, 8};

        int[] unionArray = findUnion(arr1, arr2);

        System.out.print("Union of two arrays: ");
        for (int num : unionArray) {
            System.out.print(num + " ");
        }
    }

    public static int[] findUnion(int[] arr1, int[] arr2) {
        int[] combined = new int[arr1.length + arr2.length];
        int index = 0;

        // Copy elements from the first array
        for (int num : arr1) {
            combined[index++] = num;
        }

        // Add elements from the second array that are not already present
        for (int num : arr2) {
            boolean found = false;
            for (int i = 0; i < index; i++) {
                if (combined[i] == num) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                combined[index++] = num;
            }
        }

        // Create a new array with the exact size of the union
        int[] unionArray = new int[index];
        System.arraycopy(combined, 0, unionArray, 0, index);

        return unionArray;
    }
}
