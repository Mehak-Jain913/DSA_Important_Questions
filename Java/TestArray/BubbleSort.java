// Question 1. Implement bubble sort algorithm that works in O(n) time in its best case.
import java.util.Arrays;
public class BubbleSort {
   public static void main(String[] args) {
    int arr[]={7,5,3,1,0,8,11,19};//given array
    System.out.println("The Array After Sorting Is : ");
      sort(arr);//function call
   }
   public static void sort(int arr[]){
    int n=arr.length;
    for(int i=0;i<n-1;i++){
        for(int j=0;j<n-i-1;j++){
            if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
    System.out.println(Arrays.toString(arr));
   }
}
//modified sorted array TC=o(n)
// TC of BubbleSort is o(n^2)->In Worst And Average Case
