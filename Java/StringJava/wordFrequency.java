public class wordFrequency {

    public static int findFrequency(String str, String temp) {
        // Convert to lowercase to make it case-insensitive
        String[] words = str.split("\\s+");
        int count = 0;

        for (String word : words) {
            // Remove punctuation if any
            word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
            System.out.print(word);//for check->word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();
            if (word.equals(temp.toLowerCase())) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        String str = "let's learn dsa in simple way dsa is imp";
        String temp = "dsa";

        int frequency = findFrequency(str, temp);
        System.out.println();
        System.out.println("Frequency of \"" + temp + "\": " + frequency);
    }
}
