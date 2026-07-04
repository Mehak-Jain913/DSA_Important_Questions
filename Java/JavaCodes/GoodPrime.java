//13.Check whether number is good prime or not.
import java.util.Scanner;

public class GoodPrime {
    public static void main(String[] args) {
       Scanner num=new Scanner(System.in);
       int number=num.nextInt();
       int sum=0;
            if (isPrime(number)) {//true
                System.out.println("prime");
            }else{
                while(number>0){
                    int r=number%10;
                    sum=sum+r;
                    number=number/10;
            }
                if(isPrime(sum)){
                    System.out.println("Number is a Good Prime");
                } else{
                    System.out.println("Number is Not a Good Prime");
                }
            }
            num.close();
        }
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= (int)Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}

