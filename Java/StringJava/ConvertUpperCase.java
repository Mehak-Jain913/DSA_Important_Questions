public class ConvertUpperCase {
    public static void printVowels(String str) {
        char ch;
        for (int i = 0; i < str.length(); i++) {
            ch = str.charAt(i);
            if (ch == 'a' || ch == 'e') {
                System.out.println(ch);
            }
        }
    }

    public static void totalWords(String str) {
        char ch;
        int count = 1;
        int upperCount = 0;
        for (int i = 0; i < str.length(); i++) {
            ch = str.charAt(i);
            if (ch == ' ') {
                count++;
            }
            if (ch >= 'A' && ch <= 'Z') {
                upperCount++;
            }
        }
        System.out.println(str + " has " + count + " words");
        System.out.println(str + " has " + upperCount + " uppercase letters");
    }

    public static void toUpper(String str) {
        char ch;
        String temp = "";
        for (int i = 0; i < str.length(); i++) {
            ch = str.charAt(i);
            if (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')
                ch = (char) (str.charAt(i) - 32);
            temp += ch;
        }
        System.out.println(temp);
    }

    public static void change(String str, char ch1, char ch2) {
        char ch;
        String temp = "";
        for (int i = 0; i < str.length(); i++) {
            ch = str.charAt(i);
            if (str.charAt(i) == ch1)
                temp += ch2;
            else if (str.charAt(i) == ch2)
                temp += ch1;
            else
                temp += ch;
        }
        System.out.println(temp);
    }

    public static void main(String[] args) {

        String str = "apple";
        toUpper(str);
        change(str, 'a', 'p');

        /*
         * str = apple, ch1 = 'a', ch2 = 'p'
         * paale
         * 
         */

    }
}

/*
 * A -> 65, Z - 90
 * a -> 97, z - 122
 * 0 -> 48, 9 -> 57
 * whitespace = 32
 * abc -> ABC
 * ch-32
 */
