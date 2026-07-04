public class MaxConsecutiveOnes {

    public static void main(String[] args) {
        int[] arr = {1, 0, 0, 0, 1, 1, 1, 1, 1, 0, 1, 1, 1, 1};
        maxConsecutive(arr);
    }

    public static void maxConsecutive(int[] arr) {
        int count = 0;
        int max = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 1) {
                count++;
            }
            else {
                if (max < count) {
                    max = count;
                    count = 0;
                }
            }

        }

        System.out.println(max);
    }
}

