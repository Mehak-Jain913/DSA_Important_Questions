import java.util.*;

public class Neon {
    public static void isneon(int n) {
        int square = (int) Math.pow(n, 2);
        // System.out.print(square);
        int sum = 0;
        while (square > 0) {
            int lastDigit = square % 10;
            sum += lastDigit;
            square /= 10;
        }
        if (n == sum) {
            System.out.println(n + "  is neon");
        } else {
            System.out.println(n + "  is not neon");
        }
    }

    public static void main(String[] args) {
        System.out.print("Enter the number : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.close();
        isneon(n);
    }
}
