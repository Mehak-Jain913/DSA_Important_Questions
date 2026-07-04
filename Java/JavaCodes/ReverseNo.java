//7.reverse number
import java.util.*;

public class ReverseNo {
    public static int reverse(int number){
        int sum=0;
        while(number>0){
        int r=number%10;
        sum=sum*10+r;
        number=number/10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int number=num.nextInt();
        int result=reverse(number);
        System.out.println(result);
         num.close();
    }  //there is no need to declare a function if we are using after main function . 
}

