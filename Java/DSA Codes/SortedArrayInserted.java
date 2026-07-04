import java.util.Arrays;
public class SortedArrayInserted{
    
    // Method to display the array
    public static void display(int[] arr, int n) {
        System.out.println(Arrays.toString(arr));
        System.out.println();
    }

    // Method to perform insertion sort
    public static void insertionSort(int[] arr, int n) {
        int card, j;
        /*
         * [0, 1, 2, 4, 5]
         * 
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

    public static void binarySearch(int arr[], int low, int high, int target){
        /*
         * [1, 1, 1, 1, 1, 1, 2, 2, 3, 4, 6, 7, 9]
         * target = 1
         * low = 0
         * high = n-1
         * mid = low+high/2
         */
        int mid=0;
        int index = -1;
        while(low <= high){
            mid = (low+high)/2;
            if(arr[mid] == target){  
                index = mid;              
                // high = mid-1;//First Occurence
                low=mid+1;//Last Occurence
            }
            else if(target < arr[mid]){
                high = mid-1;
            }
            else{
                low = mid+1;
            }
        }
        if(index != -1){
            // System.out.println(target + " found at index " + index + " for the first time.");
             System.out.println(target + " found at index " + index + " for the last time.");
        }
        else{
            System.out.print("The Element is Inserted at index :");
            System.out.println(mid);
        }
    }

    public static void main(String[] args) {
        int[] arr = { 1, 1, 1, 1, 1, 1, 2, 2, 3, 4, 6, 7, 9 };//Repeated
        // int[] arr = { 1, 2, 3, 4, 6, 7, 9 };//Non Repeated
        int n = arr.length;
        // insertionSort(arr, n);
        // display(arr, n);
        binarySearch(arr, 0, n - 1, 5);
    }
}