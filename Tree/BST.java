
import java.util.ArrayList;

class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

public class BST {

    public static Node insert(Node root, int val) {
        if (root == null) {
            root = new Node(val);
            return root;
        }
        if (root.data > val) {
            root.left = insert(root.left, val);
        } else {
            root.right = insert(root.right, val);
        }
        return root;
    }

    public static void inOrder(Node root) {
        if (root == null) {
            return;
        }
        inOrder(root.left);
        System.out.print(root.data + " ");
        inOrder(root.right);
    }

    public static boolean search(Node root, int key) {
        if (root == null) {
            System.out.println("key not found");
            return false;
        } else if (root.data == key) {
            System.out.println("Key found");
            return true;
        } else if (root.data > key) {
            return search(root.left, key);
        } else {
            return search(root.right, key);
        }
    }

    public static Node delete(Node root, int val) {
        if (root == null) {
            System.out.println("Tree is Empty Nothing to delete");
            return null;
        } else if (root.data < val) {
            root.right = delete(root.right, val);
        } else if (root.data > val) {
            root.left = delete(root.left, val);
        } else {
            if (root.left == null && root.right == null) {
                return null;
            } else if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                Node IS = inorderSuccessor(root.right);
                root.data = IS.data;
                root.right = delete(root.right, IS.data);
            }
        }
        return root;
    }

    public static Node inorderSuccessor(Node root) {

        while (root.left != null) {
            root = root.left;
        }
        return root;
    }

    public static void numberInRange(Node root, int X, int Y) {
        if (root == null) {
            return;
        }
        if (X <= root.data && root.data <= Y) {
            numberInRange(root.left, X, Y);
            System.out.print(root.data + " ");
            numberInRange(root.right, X, Y);
        } else if (root.data < Y) {
            numberInRange(root.right, X, Y);
        } else {
            numberInRange(root.left, X, Y);
        }
    }

    public static void printPath(ArrayList<Integer> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i) + " ");
        }
        System.out.println();
    }

    public static void PrintPathRootToLeaf(Node root, ArrayList<Integer> path) {
        if (root == null) {
            return;
        }
        path.add(root.data);
        if (root.left == null && root.right == null) {
            printPath(path);
        } else {
            PrintPathRootToLeaf(root.left, path);
            PrintPathRootToLeaf(root.right, path);
        }
        path.remove(path.size() - 1);
    }

    public static void main(String[] args) {
        int values[] = { 5, 1, 3, 4, 2, 7 };
        Node root = null;

        for (int i = 0; i < values.length; i++) {
            root = insert(root, values[i]);
        }

        inOrder(root);
        System.out.println(" ");
        search(root, 3);

        root = delete(root, 3);
        inOrder(root);

        System.out.println();
        numberInRange(root, 1, 5);

        System.out.println();
        ArrayList<Integer> path = new ArrayList<>();
        PrintPathRootToLeaf(root, path);
    }
}

// T.C->search->O(h) ,h->height of tree
// Inorder Traversal of BST is always sorted
// BST make searching faster than normal binary tree because of its properties
// For Balancedd BST->T.C->O(logn) ,h->logn