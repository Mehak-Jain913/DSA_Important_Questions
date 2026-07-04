import java.util.Scanner;

public class MaximumNoDigits {
    public static void main(String[] args) {
        System.out.print("Enter Number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        while (num > 0) {
            int r = num % 10;
            if(r>max){
                max=r;
            }
            if(r<min){
                min=r;
            }
            num = num / 10;
        }
        System.out.println("Maximum Digit: "+max);
        System.out.println("Minimum Digit: "+min);
        sc.close();
    }
}

