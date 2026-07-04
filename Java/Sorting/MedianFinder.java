import java.util.Arrays;

public class MedianFinder {

    public static double findMedian(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length;

        if (n % 2 == 0) {
            int mid1 = arr[n / 2 - 1];
            int mid2 = arr[n / 2];
            return (double) (mid1 + mid2) / 2;
        } else {
            return arr[n / 2];
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 2, 4, 5};
        double median1 = findMedian(arr1);
        System.out.println("Median of arr1: " + median1);

        int[] arr2 = {1, 3, 2, 4};
        double median2 = findMedian(arr2);
        System.out.println("Median of arr2: " + median2);
    }
}