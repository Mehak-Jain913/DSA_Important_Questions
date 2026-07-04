//9.check whether it is Armstrong number or not ->153 ,1634 are a Armstrong Numbers.
import java.util.*;

public class Armstrong {

    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int number = num.nextInt();
        if (SumDigits(number) == number) {
            System.out.println(number + " is a Armstrong Number");
        } else {
            System.out.println(number + " is Not a Armstrong Number");
        }
        num.close();
    }

    public static int counter(int number) {
        int count = 0;
        while (number > 0) {
            number = number / 10;
            count++;
        }
        return count;
    }

    public static int SumDigits(int number) {

        int sum = 0;
        int n = counter(number);
        while (number > 0) {
            int r = number % 10;
            sum = sum + (int) Math.pow(r, n);
            number = number / 10;
        }
        return sum;
    }
}
