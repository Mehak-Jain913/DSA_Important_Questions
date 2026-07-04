import java.util.Scanner;

public class Sequence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;
        System.out.print(a+" "+b+" ");
        for (int i = 1; i < n - 1; i++) {
            int next = a + b;
            System.out.print(next + " ");
            a=b;
            b=next;
        }
        sc.close();
    }
}
