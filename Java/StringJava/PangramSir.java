// TC=O(n)
import java.util.Arrays;
public class PangramSir {

    public static boolean isPangram(String str){
        /*  "The quick brown fox jumps over the lazy dog" 
         * 
         *  A/a => 0
         *  B/b => 1
         *  Z/z => 25
         *  
         *  
         *  
         *  66 - 65 => 1
         * 
        */
        int frequency[] = new int[26]; // Hashing

        Arrays.fill(frequency, 0);
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            int index = 0;
            if(ch >= 'A' && ch <= 'Z'){
                index = ch-65;
            }
            else if(ch >= 'a' && ch <= 'z'){
                index = ch - 97;
            }
            frequency[index]++;
        }
        for(int i = 0; i < frequency.length; i++){
            if(frequency[i] == 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        
        String str = "The quick brown fox jumps over the lazy dog";
        if(isPangram(str)){
            System.out.println(str + " is a Pangram string");
        }
        else{
            System.out.println(str + " is not a Pangram string");
        }
    }

}