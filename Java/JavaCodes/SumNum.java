//6.sum of a digits of a number And number of digits.
import java.util.*;

public class SumNum {
    public static int digitsSum(int number){
        int sum=0;
        int count=0;
        while(number>0){
        int r=number%10;
        count++;
        sum=sum+r;
        number=number/10;
        }
        System.out.println(count);
        return sum;
    }
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int number=num.nextInt();
        int result=digitsSum(number);
        System.out.println(result);
        num.close();
    }     
}
