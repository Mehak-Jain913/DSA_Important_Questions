public class PangramCheck {

    public static boolean isPangram(String sentence) {
        boolean[] alphabet = new boolean[26];

        sentence = sentence.toLowerCase();

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                alphabet[ch - 'a'] = true;
            }
        }

        // Check if all letters are present
        for (boolean present : alphabet) {
            if (!present) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        String s1 = "The quick brown fox jumps over the lazy dog";

        if (isPangram(s1)) {
            System.out.println("The sentence is a pangram.");
        } else {
            System.out.println("The sentence is not a pangram.");
        }
    }
}

