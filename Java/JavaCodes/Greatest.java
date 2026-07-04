//3.Greatest Among Three Numbers  
import java.util.*;

public class Greatest {
    public static void main(String args[]) {
       Scanner num=new Scanner(System.in);
       int a=num.nextInt();
        int b=num.nextInt();
         int c=num.nextInt();
       if(a>b){
           if(a>c){
               System.out.println(a+" is greater");
    }else{
       System.out.println(c+" is greater");
           }
       }
       else if(b>c){
           System.out.println(b+" is greater");
       }
       else{ 
           System.out.println(c+" is greater");
       }
       num.close();
     }
  }  
