import java.util.Scanner;

public class PatternActualCode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows:");
        int n = sc.nextInt();
        int count = 1;
        for (int i = 1; i <= n; i++) {
            // odd row
            if (i % 2 != 0) {
                for (int j = 1; j <= i; j++) {
                    System.out.print(count + " ");
                    count++;
                }
            } else {
                // even row
                int value = count + i - 1;
                for (int j = 1; j <= i; j++) {
                    System.out.print(value + " ");
                    value--;
                }
                count = value + i + 1;
            }
            System.out.println();
        }
        sc.close();
    }
}