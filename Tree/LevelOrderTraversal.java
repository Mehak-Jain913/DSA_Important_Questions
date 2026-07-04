import java.util.LinkedList;
import java.util.Queue;

class Node {
    int data;
    Node left;
    Node Right;

    Node(int data) {
        this.data = data;
        this.left = null;
        this.Right = null;
    }
}

public class LevelOrderTraversal {

    public static int idx = -1;

    public static Node buildTree(int nodes[]) {
        idx++;
        if (nodes[idx] == -1) {
            return null;
        }
        Node newNode = new Node(nodes[idx]);
        newNode.left = buildTree(nodes);
        newNode.Right = buildTree(nodes);
        return newNode;
    }

    public static void levelOrder(Node root) {
        if (root == null) {
            return;
        }
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null); // Marker for end of level

        while (!q.isEmpty()) {
            Node currNode = q.remove();
            if (currNode == null) {
                System.out.println(); // End of level
                if (q.isEmpty()) {
                    break; // No more nodes to process
                } else {
                    q.add(null); // Marker for next level
                }
            } else {
                System.out.print(currNode.data + " ");
                if (currNode.left != null) {
                    q.add(currNode.left);
                }
                if (currNode.Right != null) {
                    q.add(currNode.Right);
                }
            }
        }
    }// Tc: O(n) where n is the number of nodes in the tree, because we need to visit each node once.

    public static void main(String[] args) {

        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, -1 };
        Node root = buildTree(nodes);
        levelOrder(root);
    }
}