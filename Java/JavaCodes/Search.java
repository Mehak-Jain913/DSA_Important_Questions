//Linear Search
import java.util.*;

public class Search {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner item = new Scanner(System.in);
        System.out.print("Enter Elements:");
        for(int i=0;i<arr.length;i++){
            arr[i]=item.nextInt();
        }
        System.out.print("Enter Target:");
        int target=item.nextInt();
        searchTarget(arr,target);
        item.close();
    }
    public static void searchTarget(int arr[],int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
               System.out.println("Target found at index "+i);
            }
        }
    }
}