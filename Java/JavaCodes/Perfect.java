//1.Print all factors of a number ,their count and sum of factors excluding number itself ,check whether number is a perfect number or not.  
import java.util.*;

public class Perfect {
    public static void main(String args[]) {
        Scanner number = new Scanner(System.in);
        int num = number.nextInt();
        int half = num / 2;
        int count=1;
        int sum=0;
        System.out.println("The Factors are:");
        for (int i = 1; i <= half; i++) {
            if(num%i==0){
            System.out.print(i + " ");
            count++;
            sum+=i;
            }
        }
        
        System.out.println(num);
        System.out.println("The number of factors are:"+count);
        System.out.println(sum);
        if(sum==num){
            System.out.println("perfect number");
        }else{
            System.out.println("not a perfect number");
        }//number.close()-> when Scanner class object is no useful-(optional)
        number.close();
    }
}

