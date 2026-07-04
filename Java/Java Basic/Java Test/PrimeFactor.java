import java.util.Scanner;

public class PrimeFactor {
    public static boolean primeFactors(int n) {
        if (n <= 1) {
            return false;
        }
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        return isPrime;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        for (int i = 2; i <= num; i++) {
            if (num % i == 0) {
                if (primeFactors(i)) {
                    System.out.println("The Prime Factors are : " + i);
                }
            }
        }
        sc.close();
    }
}
