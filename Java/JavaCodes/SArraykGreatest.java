import java.util.Arrays;
import java.util.Scanner;

public class SArraykGreatest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Size Of Array: ");
        int n = sc.nextInt();
        int nums[] = new int[n];
        System.out.print("Enter The Elements of Array: ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        System.out.print("Enter Which Kth Greatest Element We Want: ");
        int k = sc.nextInt();
        System.out.println("So The kth Greatest Value is " + findKthLargest(nums, k));
        sc.close();
    }

    public static int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];
    }
}
