import java.util.Arrays;
import java.util.Scanner;

public class ReverseEle {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner item = new Scanner(System.in);
        System.out.print("Enter Elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = item.nextInt();
        }
        System.out.println("The Elements are: "+Arrays.toString(arr));
        reverse(arr);
        item.close();
    } 
    public static void reverse(int arr[]){
        int n=arr.length;
        System.out.print("The Reverse Sequence of Elements are:");
        for (int i =n-1; i >=0; i--) {
            System.out.print(arr[i]+" ");
        }
    }
}
