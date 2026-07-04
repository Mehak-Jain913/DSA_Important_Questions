public class MinimumDistance {

    public static int findMinWordDifference(String str, String first, String second) {
        String[] words = str.split("\\s+");
        int minDistance = Integer.MAX_VALUE;

        int lastPosFirst = -1;
        int lastPosSecond = -1;

        for (int i = 0; i < words.length; i++) {
            // Remove punctuation if any (basic approach)
            String word = words[i].replaceAll("[^a-zA-Z]", "").toLowerCase();

            if (word.equals(first)) {
                lastPosFirst = i;
                if (lastPosSecond != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastPosFirst - lastPosSecond) - 1);
                }
            } else if (word.equals(second)) {
                lastPosSecond = i;
                if (lastPosFirst != -1) {
                    minDistance = Math.min(minDistance, Math.abs(lastPosFirst - lastPosSecond) - 1);
                }
            }
        }

        return (minDistance == Integer.MAX_VALUE) ? -1 : minDistance;
    }

    public static void main(String[] args) {
        String str = "let's learn dsa in a really simple way. dsa is simple";
        String first = "dsa";
        String second = "simple";

        int minDiff = findMinWordDifference(str, first, second);

        if (minDiff != -1) {
            System.out.println("Minimum word difference: " + minDiff);
        } else {
            System.out.println("Words not found or no valid pair.");
        }
    }
}
