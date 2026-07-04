import java.util.Arrays;
public class Anagram {
    public static void main(String[] args){
        String str1="Listen";
        String str2="Silent";
        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();
        if(str1.length() !=str2.length()){
            System.out.println("Not an Anagram");   
        }else{
            char[] str1Array =str1.toCharArray();
            char[] str2Array =str2.toCharArray();
            Arrays.sort(str1Array);
            Arrays.sort(str2Array);
            if(Arrays.equals(str1Array, str2Array)){
                System.out.println("The Strings are Anagram");
            }else{
                System.out.println("The Strings are not Anagram");
            }
        }
    }
}

//sort(str1Array); -> Since array  is mutable we don't need to assign it back to str1Array
