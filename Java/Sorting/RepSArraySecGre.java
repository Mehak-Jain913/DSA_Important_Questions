public class RepSArraySecGre {
    public static int findSecondGreatest(int[] arr) {
        if (arr.length < 2) {
            return -1; 
        }

        int greatest = arr[arr.length - 1];
        int secondGreatest = -1; 

        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] < greatest) {
                secondGreatest = arr[i];
                break;
            }
        }

        return secondGreatest;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 2, 3, 4, 5, 5};
        int[] arr2 = {5, 5, 5, 5};
        int[] arr3 = {1, 2};
        int[] arr4 = {1};
        int[] arr5 = {1, 1, 2};

        System.out.println("Second greatest in arr1: " + findSecondGreatest(arr1)); // Output: 4
        System.out.println("Second greatest in arr2: " + findSecondGreatest(arr2)); // Output: -1
        System.out.println("Second greatest in arr3: " + findSecondGreatest(arr3)); // Output: 1
        System.out.println("Second greatest in arr4: " + findSecondGreatest(arr4)); // Output: -1
        System.out.println("Second greatest in arr5: " + findSecondGreatest(arr5)); // Output: 1
    }
}

