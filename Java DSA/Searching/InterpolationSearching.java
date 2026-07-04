class InterpolationSearching {
    // Function to perform interpolation search on a sorted array
    public static int interpolationSearch(int[] arr, int x) {
        int low = 0, high = arr.length - 1;

        while (low <= high && x >= arr[low] && x <= arr[high]) {
            // Calculate the position using the interpolation formula
            int pos = low + ((x - arr[low]) * (high - low)) / (arr[high] - arr[low]);

            // Check if the element is found
            if (arr[pos] == x) {
                return pos;
            }

            // If x is larger, x is in the upper part
            if (arr[pos] < x) {
                low = pos + 1;
            }
            // If x is smaller, x is in the lower part
            else {
                high = pos - 1;
            }
        }
        return -1; // Element not found
    }

    // Main method to test the interpolation search function
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int x = 30;
        int result = interpolationSearch(arr, x);
        if (result != -1) {
            System.out.println("Element found at index: " + result);
        } else {
            System.out.println("Element not found.");
        }
    }
}

// Time Complexity: O(n) in the worst case , in best case O(log log n) and average case O(log log n)
// Space Complexity: O(1)

//A more efficient searching algorithm for uniformly distributed sorted arrays compared to binary search.
// It estimates the position of the target value based on its value relative to the values at the bounds.
