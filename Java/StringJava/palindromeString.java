import java.util.*;
public class palindromeString {
    public static void main(String[] args) {
        System.out.print("Enter the String: ");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        // String str = "madam";
        int n = str.length();
        char first, second;
        for (int i = 0; i < str.length(); i++) {
            first = str.charAt(i);
            second = str.charAt(n - i - 1);
            if (first == second) {
                first++;
                second--;
            } else {
                System.out.println("String is not a palindrome");
                sc.close();
                return;
            }
        }
        System.out.println("String is a palindrome");
        sc.close();
    }
}
