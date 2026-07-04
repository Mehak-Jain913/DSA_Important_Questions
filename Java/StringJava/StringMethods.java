import java.util.Arrays;

public class StringMethods {
    public static void main(String[] args) {

        String str = "let's learn dsa in simple way";
        String temp = "dsa";
        System.out.println(str.contains(temp)); // true or False->Boolean Value
        String [] words = str.split(" ");//delimeter->in what words are separate.
        System.out.println(words.length);
        System.out.println(Arrays.toString(words));
        //reverse
        for(int i = words.length-1; i >= 0; i--){
            System.out.print(words[i] + " ");
        }
    }
}
