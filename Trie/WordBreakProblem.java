public class WordBreakProblem {

    static class TrieNode {
        TrieNode[] children;
        boolean isEndOfWord;

        public TrieNode() {
            children = new TrieNode[26];
            isEndOfWord = false;
        }
    }

    static TrieNode root = new TrieNode();

    static void insert(String word) {
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (current.children[idx] == null) {
                current.children[idx] = new TrieNode();
            }

            current = current.children[idx];
        }
        current.isEndOfWord = true;
    }

    static boolean search(String word) {
        TrieNode current = root;

        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';

            if (current.children[idx] == null) {
                return false;
            }

            current = current.children[idx];
        }

        return current.isEndOfWord;
    }

    static boolean wordBreak(String str) {

        if (str.length() == 0) {
            return true;
        }

        for (int i = str.length() - 1; i >= 0; i--) {

            String prefix = str.substring(0, i);
            String suffix = str.substring(i);

            if (search(suffix) && wordBreak(prefix)) {
                return true;
            }
        }

        return false;
    }

    public static String ans = "";

    public static void longestWord(TrieNode root, StringBuilder temp) {
        if (root == null) {
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (root.children[i] != null && root.children[i].isEndOfWord) {
                char ch = (char) (i + 'a');
                temp.append(ch);
                if (temp.length() > ans.length()) {
                    ans = temp.toString(); // The reason of using temp.toString() instead of ans=temp is that temp is a
                                           // StringBuilder object, and we need to convert it to a String before
                                           // assigning it to ans. If we were to assign temp directly to ans, we would
                                           // be assigning the reference of the StringBuilder object to ans, which is
                                           // not what we want. We want ans to hold the actual string value that temp
                                           // represents at that moment, hence we use temp.toString() to get the string
                                           // representation of the current state of temp.
                }
                longestWord(root.children[i], temp);
                temp.deleteCharAt(temp.length() - 1);
            }
        }
    }

    public static void main(String[] args) {
        // String words[] = { "i", "like", "sam", "samsung", "mobile", "ice" };
        // String str = "ilikesamsung";
        // for (String word : words) {
        // insert(word);
        // }
        // System.out.println(wordBreak(str));
        // System.out.println(search("ice"));

        String[] words = { "a", "ap", "app", "appl", "apple", "apply" };
        for (String word : words) {
            insert(word);
        }

        longestWord(root, new StringBuilder(""));
        System.out.println(ans);
    }
}

// Trie is called prefix tree because it is used to store a collection of
// strings where each string is represented as a path from the root to a leaf
// node. The common prefixes of the strings are shared among the nodes in the
// trie, which allows for efficient storage and retrieval of strings based on
// their prefixes.

// Trie is called suffix tree because it can also be used to store a collection
// of strings where each string is represented as a path from the root to a leaf
// node, but in this case, the common suffixes of the strings are shared among
// the nodes in the trie. This allows for efficient storage and retrieval of
// strings based on their suffixes.

// Trie is called a dictionary tree because it can be used to store a collection
// of words, similar to a dictionary. Each node in the trie represents a
// character, and the path from the root to a leaf node represents a complete
// word. This allows for efficient storage and retrieval of words based on their
// prefixes or suffixes, making it useful for applications such as autocomplete
// and spell checking.
