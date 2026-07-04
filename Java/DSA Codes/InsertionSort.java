import java.util.Arrays;

public class InsertionSort {

    // Method to display the array
    public static void display(int[] arr, int n) {
        System.out.println(Arrays.toString(arr));
        System.out.println();
    }

    // Method to perform insertion sort
    public static void insertionSort(int[] arr, int n) {
        int card, j;
        /*
         *  [0, 1, 2, 4, 5]         
         *  i = 1
         *  j = 0
         *  card = arr[1]=1
         */
        for (int i = 1; i < n; i++) {
            // To store card in hand
            card = arr[i];
            // Start inner loop from i-1
            j = i - 1;

            // inner loop to place the new card in its position
            // and to shift all the other cards to the right of them
            while (j >= 0 && arr[j] > card) {
                // right shift cards by 1
                arr[j + 1] = arr[j];
                j--;
            }
            // Place card in its appropriate position pointed by j+1
            arr[j + 1] = card;
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 1, 2, 3, 5};
        // To find the number of elements present in the array
        int n = arr.length;
        
        System.out.println("Before sorting....");
        display(arr, n);
        
        insertionSort(arr, n);
        
        System.out.println("\nAfter sorting....");
        display(arr, n);  
    }
}

// TC=O(n^2)->Worst And Average Case
// TC=O(n)