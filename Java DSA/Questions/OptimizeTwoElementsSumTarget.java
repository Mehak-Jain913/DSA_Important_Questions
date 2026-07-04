import java.util.HashMap;

public class OptimizeTwoElementsSumTarget {

    public static int[] findElementsWithSum(int[] arr, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];

            if (map.containsKey(complement)) {
                System.out.println("Elements found: " + arr[i] + " and " + complement);
                return new int[] { arr[i], complement };
            }
            map.put(arr[i], i);
        }

        System.out.println("No elements found with given sum");
        return new int[] { -1, -1 }; // safe return if no result found
    }

    public static void main(String[] args) {
        int arr[] = { 10, 15, 3, 7 };
        int target = 17;
        findElementsWithSum(arr, target);
    }
}

// The Time Complexity of this code is O(n)
// for(int num : arr){} -> This is a for-each loop that iterates through each
// element in the array 'arr'.
