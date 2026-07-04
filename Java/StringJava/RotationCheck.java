public class RotationCheck {

    public static boolean areRotations(String s1, String s2) {
        // Check if lengths are equal and not null
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }

        // Concatenate s1 with itself and check if s2 is a substring
        String temp = s1 + s1;
        return temp.contains(s2);
    }

    public static void main(String[] args) {
        String s1 = "abcd";
        String s2 = "cdab";

        if (areRotations(s1, s2)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
    }
}
