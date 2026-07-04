import java.util.Arrays;

public class TwoArrayFSingle {
    public static Boolean palindromeCheck(String getWord) {
        for (int i = 0; i < getWord.length(); i++) {
            if (getWord.charAt(i) != getWord.charAt(getWord.length() - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public static int palindromeCount(String[] words) {
        int A = 0;
        for (int i = 0; i < words.length; i++) {
            String getWord = words[i];
            if (palindromeCheck(getWord)) {
                A++;
            }
        }
        return A;
    }

    public static void separateArrays(String[] words) {
        String Palin[] = new String[palindromeCount(words)];
        String nonPalin[] = new String[words.length - palindromeCount(words)];
        int p = 0;
        int q = 0;
        for (int i = 0; i < words.length; i++) {
            if (palindromeCheck(words[i])) {
                Palin[p] = words[i];
                p++;
            } else {
                nonPalin[q] = words[i];
                q++;
            }
        }
        System.out.println("The Array which having the palindrome words is : " + Arrays.toString(Palin));
        System.out.println("The Array which having the non palindrome words is : " + Arrays.toString(nonPalin));
    }

    public static void main(String args[]) {
        String line = "naman raja sunny nayan boby aca";
        String words[] = line.split(" ");
        System.out.println("The Array which having the palindrome and non palindrome words : " + Arrays.toString(words));
        separateArrays(words);
    }
}