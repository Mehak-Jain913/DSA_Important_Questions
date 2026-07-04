import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = sc.nextLine();
        int n = str.length();
        boolean isPalindrome = false;
        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == str.charAt(n - i - 1)) {
                isPalindrome = true;
                break;
            }
        }
        if (!isPalindrome) {
            System.out.println("The Given String is not a Palindrome!");
        } else {
            System.out.println("The Given String is a Palindrome!");
        }
        sc.close();
    }
}

//equals()