
//Convert in Capatalize
import java.util.Scanner;

public class TitleCase {

    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        String[] words = str.split(" ");
        StringBuilder titleCase = new StringBuilder();
        for (String word : words) {
            if (word.length() > 0) {
                titleCase.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(" ");
            }
        }
        return titleCase.toString().trim();
    }

    public static void main(String[] args) {
        System.out.print("Enter a String : ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String newStr = toTitleCase(str);
        System.out.println("The Original String is: " + str);
        System.out.println("The TitleCase Converted String is: " + newStr);
        sc.close();
    }
}

/*
 * import java.util.Scanner;
 * 
 * public class TitleCaseWithoutInBuiltFunction {
 * public static String toTitleCase(String str) {
 * if(str == null || str.isEmpty()){
 * return str;
 * }
 * StringBuilder titleCase = new StringBuilder();
 * boolean wordStart = true;
 * for (char c : str.toCharArray()) {
 * if (Character.isSpaceChar(c)) {
 * wordStart = true;
 * titleCase.append(c);
 * } else {
 * if (wordStart) {
 * titleCase.append(Character.toUpperCase(c));
 * wordStart = false;
 * } else {
 * titleCase.append(Character.toLowerCase(c));
 * }
 * }
 * }
 * return titleCase.toString().trim();
 * }
 * 
 * public static void main(String[] args) {
 * System.out.print("Enter a String : ");
 * Scanner sc = new Scanner(System.in);
 * String str = sc.nextLine();
 * String newStr = toTitleCase(str);
 * System.out.println("The Original String is: " + str);
 * System.out.println("The TitleCase Converted String is: " + newStr);
 * sc.close();
 * }
 * }
 * 
 */
