//5.Prime or Not
import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
       Scanner num=new Scanner(System.in);
       int number=num.nextInt();
            if (isPrime(number)) {//true
                System.out.println("prime");
            }else{
                System.out.println("non prime");
            }
            num.close();
        }
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <=(int)Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
