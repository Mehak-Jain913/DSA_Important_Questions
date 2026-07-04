// Question 7. WAP to find  number from array that appears only single time in an array having all rest numbers occurred twice in O(n) time.
public class SingleNumber {

    public static int findSingle(int[] arr) {
        int result = 0;

        for (int num : arr) {
            result ^= num;
        }

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 4, 5, 3, 2};

        System.out.println("Array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        int singleNumber = findSingle(arr);
        System.out.println("The element that appears only once is: " + singleNumber);
    }
}

