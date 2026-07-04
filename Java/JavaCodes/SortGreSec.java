public class SortGreSec {

    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 7, 9, 10 };
        findGreatestAndSecondLargest(arr);
    }

    public static void findGreatestAndSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array should have at least two elements.");
            return;
        }

        int largest = arr[arr.length - 1];
        int secondLargest = arr[arr.length - 2];

        if (largest == secondLargest) {
            int i = arr.length - 2;
            while (i >= 0 && arr[i] == largest) {
                i--;
            }
            if (i >= 0) {
                secondLargest = arr[i];
            } else {
                System.out.println("There is no second largest element.");
                return;
            }
        }
        System.out.println("Largest element: " + largest);
        System.out.println("Second largest element: " + secondLargest);
    }
}
