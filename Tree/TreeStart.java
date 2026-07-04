
import com.sun.source.tree.Tree;

public class TreeStart {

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

    static class BinaryTree {
        static int idx = -1; // The reason to start with -1 is because we are incrementing idx at the
                             // beginning of the buildTree method, so the first time it is called, idx will
                             // be 0, which corresponds to the first element of the nodes array.

        public static Node buildTree(int nodes[]) {
            idx++;
            if (nodes[idx] == -1) {
                return null;
            }
            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);
            return newNode;
        }

        public static void preOrder(Node root) {
            if (root == null) {
                return;
            }
            System.out.print(root.data + " ");
            preOrder(root.left);
            preOrder(root.right);
        }

        public static void postOrder(Node root) {
            if (root == null) {
                return;
            }
            postOrder(root.left);
            postOrder(root.right);
            System.out.print(root.data + " ");
        }

        public static void inOrder(Node root) {
            if (root == null) {
                return;
            }
            inOrder(root.left);
            System.out.print(root.data + " ");
            inOrder(root.right);
        }

        public static int countOfNodes(Node root) {
            if (root == null) {
                return 0;
            }
            int leftNodes = countOfNodes(root.left);
            int rightNodes = countOfNodes(root.right);
            return leftNodes + rightNodes + 1;
        }// Tc: O(n) where n is the number of nodes in the tree, because we need to visit
         // each node once to count it.

        public static int sumOfNodesData(Node root) {
            if (root == null) {
                return 0;
            }

            int leftSum = sumOfNodesData(root.left);
            int rightSum = sumOfNodesData(root.right);
            return leftSum + rightSum + root.data;
        }

        public static int heightOfTree(Node root) {
            if (root == null) {
                return 0;
            }
            int leftHeight = heightOfTree(root.left);
            int rightHeight = heightOfTree(root.right);
            return Math.max(leftHeight, rightHeight) + 1;
        } // Heigth of tree is the number of levels in the tree.

        public static int heightOfTreeEdge(Node root) {
            if (root == null) {
                return -1;
            }
            int leftHeight = heightOfTree(root.left);
            int rightHeight = heightOfTree(root.right);
            return Math.max(leftHeight, rightHeight) + 1;
        } // Heigth of tree is the number of edges in the tree from root to the deepest
          // leaf.

        // #Diameter of tree - Number of nodes in the longest path between any two leaf
        // nodes in the tree.
        // Only left , Only right , passing through root
        public static int diameterOfTree(Node root) {
            if (root == null) {
                return 0;
            }
            int leftDiameter = diameterOfTree(root.left);
            int rightDiameter = diameterOfTree(root.right);
            int selfDiameter = heightOfTree(root.left) + heightOfTree(root.right) + 1;
            return Math.max(selfDiameter, Math.max(leftDiameter, rightDiameter));
        }// Tc: O(n^2) because for each node, we are calculating the height of its left
         // and right subtrees, which takes O(n) time, and we are doing this for all n
         // nodes in the tree.


         // Optimized Diameter of Tree - O(n)
        static class TreeInfo {
            int diameter;
            int height;

            TreeInfo(int diameter , int height){
                this.diameter = diameter;
                this.height = height;
            }
        }

        public static TreeInfo diameterOfOpTreeInfo(Node root){
            if(root == null){
                return new TreeInfo(0, 0);
            }
            TreeInfo leftInfo = diameterOfOpTreeInfo(root.left);
            TreeInfo rightInfo = diameterOfOpTreeInfo(root.right);

            int diameter1 = leftInfo.diameter;
            int diameter2 = rightInfo.diameter;
            int diameter3 = leftInfo.height + rightInfo.height + 1;
            int finalDiameter = Math.max(diameter3, Math.max(diameter1, diameter2));
            TreeInfo finalInfo = new TreeInfo(finalDiameter, Math.max(leftInfo.height, rightInfo.height) + 1);
            return finalInfo;
        }

    }

    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, -1 };
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println(root.data);
        tree.preOrder(root);
        System.out.println();
        tree.postOrder(root);
        System.out.println();
        tree.inOrder(root);
        System.out.println();
        System.out.println(tree.countOfNodes(root));
        System.out.println(tree.sumOfNodesData(root));
        System.out.println(tree.heightOfTree(root));
        System.out.println(tree.heightOfTreeEdge(root));
        System.out.println(tree.diameterOfTree(root));
        System.out.println(tree.diameterOfOpTreeInfo(root).diameter);
    }
}

// Four Rotations Code
// Iterator
// Comparater

//for return array -> return new int[]{dia , height}