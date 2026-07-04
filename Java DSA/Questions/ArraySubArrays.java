public class ArraySubArrays {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4};
        printAllSubArrays(array);
    }

    public static void printAllSubArrays(int[] array) {
        int n = array.length;
        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {
                printSubArray(array, start, end);
            }
            System.out.println();
        }
    }

    private static void printSubArray(int[] array, int start, int end) {
        System.out.print("[");
        for (int i = start; i <= end; i++) {
            System.out.print(array[i]);
            if (i < end) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}