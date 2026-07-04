class node {

    int data;
    node left;
    node right;

    node(int data) {
        this.data = data;
        this.left = this.right = null;
    }

}

public class BST {

    node root;

    BST() {
        root = null;
    }

    public node insert(node root, int data) {
        node temp = new node(data);
        if (root == null) {
            root = temp;
            return root;
        } else if (root.data > data) {
            root.left = insert(root.left, data);
        } else if (root.data < data) {
            root.right = insert(root.right, data);
        }
        return root;
    }

    public void preorder(node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorder(root.left);
            preorder(root.right);
        }
    }

    public void inorder(node root) {
        if (root != null) {
            inorder(root.left);
            System.out.print(root.data + " ");
            inorder(root.right);
        }
    }

    public void postorder(node root) {
        if (root != null) {
            postorder(root.left); // L
            postorder(root.right); // R
            System.out.print(root.data + " "); // Visit
        }
    }

    public void largest(node root) {
        node temp = root;
        while (temp.right != null) {
            temp = temp.right;
        }
        System.out.println("Largest data = " + temp.data);
    }

    public void leafNodes(node root) {
        if (root != null) {
            if (root.left == null && root.right == null) {
                System.out.print(root.data + " ");
            }
            leafNodes(root.left);
            leafNodes(root.right);
        }
    }

    public void search(node root, int target) {
        if (root == null) {
            System.out.println(target + " is not found");
            return;
        }
        if (root.data == target) {
            System.out.println(target + " is found");
            return;
        } else if (root.data > target) {
            search(root.left, target);
        } else if (root.data < target) {
            search(root.right, target);
        }

    }

    public static void main(String[] args) {
        BST obj = new BST();
        obj.root = obj.insert(obj.root, 50);
        obj.root = obj.insert(obj.root, 40);
        obj.root = obj.insert(obj.root, 60);
        obj.root = obj.insert(obj.root, 30);

        obj.preorder(obj.root);
        System.out.println();
        obj.inorder(obj.root);
        System.out.println();
        obj.postorder(obj.root);
        System.out.println();

        obj.largest(obj.root);
        System.out.println("Leaf nodes are: ");
        obj.leafNodes(obj.root);

        obj.search(obj.root, 30);
        obj.search(obj.root, 45);

        // System.out.println("Root's data = " + obj.root.data);
        // System.out.println("Root's left's data = " + obj.root.left.data);
        // System.out.println("Root's right's data = " + obj.root.right.data);
    }
}
