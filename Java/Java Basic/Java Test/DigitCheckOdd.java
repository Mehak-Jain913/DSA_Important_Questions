/* WAP to check if the given number has all its digits odd or not.
(e g. n = 135 has all its digits odd)*/

import java.util.Scanner;

public class DigitCheckOdd {

    public static void checkodd(int n) {
        int count = 0;
        while (n > 0) {
            int digit = n % 10;
            count = count + 1;
            n = n / 10;
        }
        if (count % 2 != 0) {
            System.out.println("The number have odd digits");
        } else {
            System.out.println("The number have even digits");
        }
    }

    public static void main(String[] args) {
        System.out.print("Enter a number :");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        checkodd(n);
        sc.close();
    }
}

