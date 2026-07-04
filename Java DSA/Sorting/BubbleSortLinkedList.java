class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class BubbleSortLinkedList {

    public static void bubbleSort(Node head) {
        Node curr = head;
        boolean swapped;
        if (head == null) {
            return;
        } else if (head.next == null) {
            return;
        } else {
            do {
                swapped = false;
                curr = head;
                while (curr.next != null) {
                    if (curr.data > curr.next.data) {
                        // Swap data
                        int temp = curr.data;
                        curr.data = curr.next.data;
                        curr.next.data = temp;
                        swapped = true;
                    }
                    curr = curr.next;
                }
            } while (swapped);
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
        bubbleSort(head);
        System.out.println("Sorted Linked List:");
        printLL(head);
    }
}
