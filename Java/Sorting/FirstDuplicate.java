import java.util.Arrays;

public class FirstDuplicate {
   public static void main(String[] args) {
      int arr[] = { 1, 2, 5, 4, 3, 4, 5 };
      int n = arr.length;
      Arrays.sort(arr);
      duplicate(arr, n);
   }

   public static void duplicate(int arr[], int n) {
      for (int i = 0; i < n; i++) {
         for (int j = i + 1; j < n; j++) {
            if (arr[i] == arr[j]) {
               System.out.print(arr[j] + " ");
               return;
            }
         }
      }
   }
}
