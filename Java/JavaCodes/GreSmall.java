import java.util.*;
public class GreSmall{
    
    public static void maxmin(int n){
    int minDigit=9;
    int maxDigit=0;
    while (n > 0) {
            int digit = n % 10;
            minDigit = Math.min(minDigit, digit);
            maxDigit = Math.max(maxDigit, digit);
            n /= 10;
        }
    System.out.println("min "+minDigit);
    System.out.println("max  "+maxDigit);
}
    public static void main(String[] args) {
        System.out.print("Enter number : ");
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        sc.close();
        System.out.println(" output : ");
        maxmin(num);
        
    }
}
