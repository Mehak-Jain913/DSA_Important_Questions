import java.util.Scanner;

public class TitleCaseWithoutInBuiltFunction {
    public static String toTitleCase(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        StringBuilder titleCase = new StringBuilder();
        boolean wordStart = true;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == ' ') {
                titleCase.append(c);
                wordStart = true;
            } else {
                if (wordStart) {
                    if (c >= 'a' && c <= 'z') {
                        titleCase.append((char) (c - 32));
                    } else {
                        titleCase.append(c);
                    }
                    wordStart = false;
                } else {
                    if (c >= 'A' & c <= 'Z') {
                        titleCase.append((char)(c + 32));
                    }else{
                        titleCase.append(c);
                    }
                }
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
