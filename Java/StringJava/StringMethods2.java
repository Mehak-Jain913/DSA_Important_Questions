public class StringMethods2 {
    public static void main(String[] args) {

        String str = "let's learn dsa in simple way. dsa is imp";
        String temp = "dsa";
        // String s = str.replace("dsa", "DSA");
        String s = str.replaceFirst("dsa", "DSA");
        System.out.println(s);

        String s1 = "sunny";
        String s2 = "Sunny";
        System.out.println(s1.equals(s2));// false
        System.out.println(s1.equalsIgnoreCase(s2));// true

        System.out.println(str.contains(temp)); // true
        System.out.println(str.substring(0, 5));
    }
}

/*
 * split(" ")
 * contains()
 * substring
 * replace and replaceFirst
 * equals and equalsIgnoreCase
 */
