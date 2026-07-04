public class ArrayDifference {

    public static void main(String[] args) {
        int[] array1 = {1, 2, 3, 4, 5};
        int[] array2 = {3, 5, 6, 7};

        int[] difference = findDifference(array1, array2);

        System.out.print("Difference: ");
        for (int num : difference) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static int[] findDifference(int[] arr1, int[] arr2) {
        int[] temp = new int[arr1.length]; // Temporary array to store the difference
        int diffCount = 0;

        for (int num1 : arr1) {
            boolean found = false;
            for (int num2 : arr2) {
                if (num1 == num2) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                temp[diffCount] = num1;
                diffCount++;
            }
        }

        int[] result = new int[diffCount]; // Result array with the correct size
        System.arraycopy(temp, 0, result, 0, diffCount);
        return result;
    }
}
