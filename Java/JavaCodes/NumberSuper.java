//12.Check whether number is a super or not->sum And multiply of digits of a number are same.
import java.util.*;

public class NumberSuper {
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        int number = n.nextInt();
        if (AccessDigits(number)) {
            System.out.println(number+" Number is a Super");
        } else {
            System.out.println(number+" Number is not a Super");
        }
        n.close();
    }

    public static boolean isSuper(int n, int m) {
        if (n == m) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean AccessDigits(int number) {
        int sum = 0;
        int multiply = 1;
        while (number > 0) {
            int r = number % 10;
            sum = sum + r;
            multiply = multiply * r;
            number = number / 10;
        }
        if (isSuper(sum, multiply)) {
            return true;
        } else {
            return false;
        }
    }
}
