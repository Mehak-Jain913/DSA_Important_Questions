import java.util.Arrays;
public class SelectionSort{
    public static void main(String args[]){
        int arr[]={0, 1, 4, 3, 4, 5, 1};

        selectionSort(arr);
        System.out.println("The Array After Sorting Is : ");
        System.out.println(Arrays.toString(arr));
    }
    public static void selectionSort(int arr[]) {
        int minIndex;
        for (int i = 0; i < arr.length; i++) {
            minIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            if (i != minIndex) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }
}
//Selection Sort Tc=O(n^2)->All
