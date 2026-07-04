import java.util.Arrays;

public class Anagram {

    public static boolean isAnagram(String s1, String s2) {

        char arr1[] = s1.toCharArray();//toCharArray() inbuilt function->String to Array
        char arr2[] = s2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        s1 = new String(arr1);//String(arr1)->Array to String
        s2 = new String(arr2);

        return s1.equals(s2);
    }

    public static void main(String[] args) {

        String s1 = "listen";
        String s2 = "silent";

        if (isAnagram(s1, s2)) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not anagram");
        }
    }
}
