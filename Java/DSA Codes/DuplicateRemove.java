public class DuplicateRemove {

    public static void display(int arr[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 3, 3, 4, 5, 5};
        display(arr, arr.length);
        int n = removeDuplicate(arr);
        display(arr, n);

    }

    public static int removeDuplicate(int[] arr) {
        int j = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                continue;
            } 
            else {
                arr[j] = arr[i];                
                j++;
            }

        }
        arr[j] = arr[arr.length-1];
        return j+1;
    }
}