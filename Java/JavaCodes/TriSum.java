public class TriSum {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int target_sum = 6;
        trisum(arr, target_sum);
    }

    public static void trisum(int arr[], int target_sum) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                for(int k=j+1;k<arr.length;k++){
                    int sum = arr[i] + arr[j]+arr[k];
                if (sum == target_sum) {
                    System.out.println("The three elements are: "+arr[i]+" "+arr[j]+" "+arr[k]);
                }
                }
            }
        }
    }
}