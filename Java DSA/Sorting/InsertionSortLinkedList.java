class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class InsertionSortLinkedList {
    public static void InsertionSort(Node head) {
        if (head == null) {
            return;
        } else if (head.next == null) {
            return;
        } else {
            Node curr = head.next;
            while (curr != null) {
                Node keyNode = curr;
                Node prev = head;
                while (prev != curr) {
                    if (keyNode.data < prev.data) {
                        // Swap data
                        int temp = keyNode.data;
                        keyNode.data = prev.data;
                        prev.data = temp;
                    }
                    prev = prev.next;
                }
                curr = curr.next;
            }
        }
    }

    public static void printLL(Node head) {
        if (head == null) {
            return;
        } else if (head.next == null) {
            System.out.print(head.data + "->");
        } else {
            Node curr = head;
            while (curr != null) {
                System.out.print(curr.data + "->");
                curr = curr.next;
            }
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = new Node(4);
        head.next = new Node(5);
        head.next.next = new Node(1);
        head.next.next.next = new Node(3);
        System.out.println("Original Linked List:");
        printLL(head);
        InsertionSort(head);
        System.out.println("Sorted Linked List:");
        printLL(head);
    }
}

/*
 * while (prev != curr) {
 * if (keyNode.data < prev.data) {
 * // Swap data
 * int temp = keyNode.data;
 * keyNode.data = prev.data;
 * prev.data = temp;
 * }
 * prev = prev.next;
 * }
 */

// The above code implements the insertion sort algorithm on a singly linked
// list by swapping the data of nodes. It iterates through each node and
// compares it with all previous nodes, swapping their data if they are out of
// order. This continues until the entire list is sorted.
