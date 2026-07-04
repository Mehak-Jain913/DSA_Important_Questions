import java.util.Scanner;

public class Super {
    public static void main(String[] args) {
        System.out.print("Enter Number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sum = 0;
        int prod = 1;
        while (num > 0) {
            int r = num % 10;
            sum = sum + r;
            prod = prod * r;
            num = num / 10;
        }
        if (sum == prod) {
            System.out.println("The Number is Super");
        } else {
            System.out.println("The Number is Not a Super");
        }
        sc.close();
    }
}

//super Number->sum=product of digits
//123 -> 1+2+3 = 6 && 1*2*3 = 6