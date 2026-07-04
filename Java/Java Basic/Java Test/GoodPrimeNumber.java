//WAP to check if given number is good prime or not.(A good prime number is the number having its sum of digits as a prime number, e.g. n = 12, its sum of digits is a prime number)

import java.util.Scanner;

public class GoodPrimeNumber {

    public static boolean isPrime(int sum) {
        boolean isPrimeNumber = true;
        for (int i = 2; i <=Math.sqrt(sum); i++) {
            if (sum % i == 0) {
                isPrimeNumber = false;
                break;
            }
        }
        return isPrimeNumber;
    }

    public static void isGoodPrime(int n) {
        int sum = 0;
        while (n > 0) {
            int r = n % 10;
            sum = sum + r;
            n = n/10;
        }
        if (isPrime(sum)) {
            System.out.println("The Number is a Good Prime Number");
        } else {
            System.out.println("The Number is not a Good Prime Number");
        }
    }

    public static void main(String[] args) {
        System.out.print("Enter a number:");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        isGoodPrime(n);
        sc.close();
    }
}