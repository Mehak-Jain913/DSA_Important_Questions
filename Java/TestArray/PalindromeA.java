// Question 5. Write down the code to check if given array is Palindrome.
import java.util.Scanner;
public class PalindromeA{
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner item = new Scanner(System.in);
        int n = arr.length;
        System.out.print("Enter Elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = item.nextInt();
        }
    isPalindrome(arr,n);
        item.close();
    }
    public static void isPalindrome(int arr[], int n) {
        int start=0;
        int end=n-1;
        while(start<end){
            if(arr[start]!=arr[end]){
                System.out.println("Not a Plindrome");
                return;
            }
            start++;
            end++;
        }
        System.out.println("a Palindrome");
    }
}
