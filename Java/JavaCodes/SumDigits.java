import java.util.Scanner;

public class SumDigits {
    public static void main(String[] args) {
        Scanner number = new Scanner(System.in);
        System.out.print("Enter Number:");
        int num = number.nextInt();
        SDigits(num);
        number.close();
    }

    public static int count(int num) {
        int counter = 0;
        while (num > 0) {
            num = num / 10;
            counter++;
        }
        return counter;
    }

    public static void SDigits(int num) {
        int data = num;
        int sum = 0;
        while (data > 0) {
            int r = data % 10;
            sum += r;
            data = data / 10;
        }
        if (sum > 9) {
            SDigits(sum);
        } else {
            System.out.println(sum);
            return;
        }
        System.out.println(sum);
    }
}
