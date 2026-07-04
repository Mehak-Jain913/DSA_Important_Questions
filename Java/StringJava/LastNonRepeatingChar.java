// WAP to find first non-repeating character in a given string
// s1 = "shashank"
// output: n 
public class LastNonRepeatingChar {

    public static char findFirstNonRepeating(String s) {
        int[] count = new int[256]; // Assuming ASCII

        // Count frequency of each character
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i)]++;
            /*
             * char ch = s.charAt(i);
             * count[ch] = count[ch] + 1;
             */
        }

        // Find first character with frequency 1
        for (int i = s.length()-1; i >0; i++) {
            if (count[s.charAt(i)] == 1) {
                return s.charAt(i);
            }
        }

        // If no non-repeating character found
        return '0';
    }

    public static void main(String[] args) {
        String s1 = "shashank";

        char result = findFirstNonRepeating(s1);

        if (result != '0') {
            System.out.println("First non-repeating character: " + result);
        } else {
            System.out.println("No non-repeating character found.");
        }
    }
}
