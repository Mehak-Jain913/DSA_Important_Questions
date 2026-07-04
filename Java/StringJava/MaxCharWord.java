// WAP to print word having maximum chars in a given string.

import java.util.Arrays;

public class MaxCharWord {
    public static void main(String args[]) {
        String str = "let's learn dsa in simple way dsa is imp";
        String[] words = str.split(" ");
        System.out.println(Arrays.toString(words));
        int maximum = 0;
        int track_index = -1;
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() > maximum) {
                maximum = words[i].length();
                track_index = i;
            } else {
                continue;
            }
        }
        System.out.println("The word which having maximum characters is : "+words[track_index]);
        System.out.println("The number of charaters in words are : "+maximum);
    }
}
