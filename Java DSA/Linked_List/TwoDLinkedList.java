class Node {
    int data;
    Node right;
    Node down;

    Node(int data) {
        this.data = data;
        this.right = null;
        this.down = null;
    }
}

public class TwoDLinkedList {

    public static Node head;

    // Insert horizontally (in the same row)
    public void insertRight(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.right != null) {
                temp = temp.right;
            }
            temp.right = newNode;
        }
    }

    // Insert vertically (in column of the given rowHead)
    public void insertDown(Node rowHead, int data) {
        Node newNode = new Node(data);
        if (rowHead == null) {
            rowHead = newNode;
        } else {
            Node temp = rowHead;
            while (temp.down != null) {
                temp = temp.down;
            }
            temp.down = newNode;
        }
    }

    // Display the 2D Linked List like a matrix
    public void display() {
        Node rowNode = head;
        while (rowNode != null) {
            Node colNode = rowNode;
            while (colNode != null) {
                System.out.print(colNode.data + " -> ");
                colNode = colNode.down;
            }
            System.out.println("null");
            rowNode = rowNode.right;
        }
    }

    public static void main(String[] args) {
        TwoDLinkedList list = new TwoDLinkedList();

        list.insertRight(1);
        list.insertRight(2);
        list.insertRight(3);

        list.insertDown(head, 4);
        list.insertDown(head, 5);
        list.insertDown(head.right, 6);
        list.insertDown(head.right, 7);
        list.insertDown(head.right.right, 8);
        list.insertDown(head.right.right, 9);

        list.display();
    }
}
