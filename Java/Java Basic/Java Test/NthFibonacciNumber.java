import java.util.Scanner;

public class NthFibonacciNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        int a = 0, b = 1;
        for (int i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println("The " + n + "th Fibonacci number is: " + b);
        sc.close();
    }
}
