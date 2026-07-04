public class PairSum {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int target_sum = 5;
        pairsum(arr, target_sum);
    }

    public static void pairsum(int arr[], int target_sum) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];
                if (sum == target_sum) {
                    System.out.println(arr[i]+" "+arr[j]);
                    System.out.println(arr[j]+" "+arr[i]);
                }
            }
        }
    }
}
