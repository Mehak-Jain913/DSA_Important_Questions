//8.check whether it is palindrome or not.
import java.util.*;

public class Palindrome {
   
    public static void main(String[] args) {
        Scanner num = new Scanner(System.in);
        int number=num.nextInt();
        if(isPalindrome(number)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a Palindrome");  
        }
        num.close();
    } 
    public static int reverse(int number){
        int sum=0;
        while(number>0){
        int r=number%10;
        sum=sum*10+r;
        number=number/10;
        }
        return sum;
    }   
    public static boolean isPalindrome(int number){
        int getNumber=reverse(number);
        if(getNumber==number){
            return true;
        }else{
            return false;
        }
  }
}

