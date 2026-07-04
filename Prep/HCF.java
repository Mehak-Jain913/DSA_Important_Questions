import java.math.BigInteger;
import java.util.Scanner;

public class HCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // while(num1!=num2){
        // if(num1>num2){
        // num1=num1 - num2;
        // }else{
        // num2=num2 - num1;
        // }
        // }
        // System.out.println("HCF is: " + num1);
        // sc.close();

        BigInteger a = BigInteger.valueOf(num1);
        BigInteger b = BigInteger.valueOf(num2);
        BigInteger hcf = a.gcd(b);
        System.out.println("HCF is: " + hcf);
        sc.close();
    }
}
