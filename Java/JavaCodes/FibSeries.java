//10.print Fibonacci series using function.
import java.util.*;

public class FibSeries {
   
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int n=num.nextInt();
        fibonacciSeries(n);
        num.close();
    } 
    public static void fibonacciSeries(int n){
        int a=0;
        int b=1;
        System.out.print("The Fibonacci Series is : "+a+" "+b+" " );
        for(int i=3;i<=n;i++){
        int next=a+b;
        System.out.print(next+" ");
        a=b;
        b=next;
        }
    }
}
