public class TwoElementsSumTarget {

    public static void main(String[] args) {
        int[] arr = { 10, 15, 3, 7, 2 };
        int target = 17;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println("Elements found: " + arr[i] + " and " + arr[j]);
                    found = true;
                }
            }
        }
        if (found == false) {
            System.out.println("No elements found that sum to the target.");
        }
    }
}

// The Time Complexity of this code is O(n^2)