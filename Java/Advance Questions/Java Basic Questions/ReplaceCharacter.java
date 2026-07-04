import java.util.Scanner;

public class ReplaceCharacter {

    public static void replaceCharacter(StringBuilder str, char ex, char newc){
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==ex){
                str.setCharAt(i,newc);
            }
        }
    }
    public static void main(String[] args){
       String str="Mehak";
       StringBuilder result=new StringBuilder(str);
       Scanner sc=new Scanner(System.in);
       System.out.print("Enter the character to be replaced: ");
       char ex = sc.next().charAt(0);
       System.out.println("Enter the new Character from which you wnat to replace: ");
       char newc = sc.next().charAt(0);
       replaceCharacter(result, ex, newc);
       System.out.print("Modified String: " + result.toString());
    }
}

//A StringBuilder have following methods -> setCharAt(), append(), insert(), delete(), replace(), reverse(), toString() etc.
//A StringBuffer is similar to StringBuilder but is synchronized and thread-safe, making it suitable for multi-threaded environments.import java.util.Scanner;
//A StringBuffer have following methods -> setCharAt(), append(), insert(), delete(), replace(), reverse(), toString() etc.
//A String have following methods -> charAt(), substring(), length(), indexOf(), toLowerCase(), toUpperCase(), trim(), replace() etc.
