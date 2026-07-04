public class SubTreeOfTree {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Check if two trees are identical
    public static boolean isIdentical(Node root, Node subroot) {

        // Case 1: both null
        if (root == null && subroot == null) {
            return true;
        }

        // Case 2: one null
        if (root == null || subroot == null) {
            return false;
        }

        // Case 3: data must match + both subtrees must match
        if (root.data == subroot.data) {
            return isIdentical(root.left, subroot.left)
                    && isIdentical(root.right, subroot.right);
        }

        return false;
    }

    // Check if subroot is subtree of root
    public static boolean isSubTree(Node root, Node subroot) {

        if (subroot == null) {
            return true; // empty tree is subtree
        }

        if (root == null) {
            return false;
        }

        // If current node matches, check identical
        if (root.data == subroot.data) {
            if (isIdentical(root, subroot)) {
                return true;
            }
        }

        // Otherwise check left or right subtree
        return isSubTree(root.left, subroot) ||
                isSubTree(root.right, subroot);
    }

    public static void main(String[] args) {

        // Main Tree
        /*
         * 1
         * / \
         * 2 3
         * / \
         * 4 5
         */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        // Subtree
        /*
         * 2
         * / \
         * 4 5
         */

        Node subroot = new Node(2);
        subroot.left = new Node(4);
        subroot.right = new Node(5);

        System.out.println(isSubTree(root, subroot));
    }
}