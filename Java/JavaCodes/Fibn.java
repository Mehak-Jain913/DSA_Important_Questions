//11.print Fibonacci series nth term using function.
import java.util.*;

public class Fibn {
   
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int n=num.nextInt();
        fibonacciSeries(n);
        num.close();
    } 
    public static void fibonacciSeries(int n){
        int a=0;
        int b=1;
        int next=b;
        for(int i=3;i<=n;i++){
        next=a+b;
        a=b;
        b=next;
        }
        System.out.print(next+" ");
    }
}
