//14.Check whether number is very good prime or not.
import java.util.Scanner;

public class VGoodPrime {
    public static void main(String[] args) {
       Scanner num=new Scanner(System.in);
       int number=num.nextInt();
       int sum=0;
            if (isPrime(number)==false) {//true
                System.out.println("Not prime");
            }else{
                while(number>0){
                    int r=number%10;
                    sum=sum+r;
                    number=number/10;
            }
                if(isPrime(sum)){
                    System.out.println("Number is a very Good Prime");
                } else{
                    System.out.println("Number is Not a very Good Prime");
                }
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

// 15.Automorphic Number.->5->25,25->625
// 16.Maximum And Minimum digit in a number
// 17.Check Whether Number is Neon or Not.->9->81->8+1=9
// 18.Sum of Digits till there will be only one digit in sum.
// 19.All prime factors of a number.
// 20.Check Whether number is perfect or not.->1+2+3=6
// 21.sum of factors of given number.


