public class InsertionSort {
    public static void insertionSort(int[] arr){
        for (int i=1;i<arr.length;i++){
            int curr= arr[i];
            int prev=i-1;
            while(prev>=0 && arr[prev]>curr){
                arr[prev+1]=arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }
    public static void main(String[] args){
        int[] arr = {64, 25, 12, 22, 11};
        insertionSort(arr);

        System.out.println("Sorted array:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

//T.C->W.C=O(n^2),A.C=O(n^2),B.C=O(n)
//S.C->O(1)
