class FindSingleElement {
    public static int findSingle(int[] arr) {
        int result = 0;
        for (int num : arr) {
            result ^= num;
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 2, 3, 4, 4, 5, 5};
        int singleElement = findSingle(arr);
        System.out.println("The single element is: " + singleElement); // Output: 3
    }
}