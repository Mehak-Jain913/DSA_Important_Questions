public class TrieStart {
    static class Node {
        Node[] children;
        boolean eow;

        public Node() {
            children = new Node[26];
            for (int i = 0; i < children.length; i++) {
                children[i] = null;
            }
            eow = false;
        }
    }

    static Node root = new Node();

    static void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {// TC = O(L) where L is the length of the word to be inserted
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            if (i == word.length() - 1) {
                curr.children[idx].eow = true;
            }
            curr = curr.children[idx];
        }
    }

    static boolean search(String key) { // TC= O(L)
        Node curr = root;
        for (int i = 0; i < key.length(); i++) {
            int idx = key.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            if (i == key.length() - 1 && curr.children[idx].eow == false) {
                return false;
            }
            curr = curr.children[idx];
        }
        return true;
    }

    static boolean startWith(String prefix) {
        Node curr = root;
        for (int i = 0; i < prefix.length(); i++) {
            if (curr.children[prefix.charAt(i) - 'a'] == null) {
                return false;
            }
            curr = curr.children[prefix.charAt(i) - 'a'];
        }
        return true;
    }

    static int countNode(Node root){
        if(root==null){
            return 0;
        }
        int count=0;
        for(int i=0;i<root.children.length;i++){
            if(root.children[i]!=null){
                count+=countNode(root.children[i]);
            }
        }
        return count+1;
    }

    public static void main(String[] args) {
        // String words[] = { "the", "a", "there", "their", "any", "here" };
        // for (String word : words) {
        //     insert(word);
        // }
        // System.out.println(search("there"));
        // System.out.println(search("thor"));
        // System.out.println(startWith("th"));
        // System.out.println(startWith("an"));

        String str="ababa";
        for(int i=0;i<str.length();i++){
            String suffix=str.substring(i);
            insert(suffix);
        }

        System.out.println(countNode(root));
    }
}

// Insert the words in the trie
// TC = O(L) where L is the length of the word to be inserted
// SC = O(L) where L is the length of the word to be inserted

// Level In tree start from 0 and increase by 1 for each level