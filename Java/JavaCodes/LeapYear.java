//2.Leap Year question   
import java.util.*;

public class LeapYear{
    public static void main(String args[]) {
       Scanner y=new Scanner(System.in);
       int year=y.nextInt();
       if(year%4==0 &&year%100!=0 || year%400==0){
           System.out.println(year+" is leap year");
       }else{
           System.out.println(year+" is not a leap year");
       }
       y.close();
    }
}

