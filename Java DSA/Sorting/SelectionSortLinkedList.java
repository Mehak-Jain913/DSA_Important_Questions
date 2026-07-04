class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SelectionSortLinkedList {

    public static void selectionSort(Node head) {
        if (head == null) {
            return;
        } else if (head.next == null) {
            return;
        } else {
            Node curr = head;
            while (curr != null) {
                Node minNode = curr;
                Node r = curr.next;
                while (r != null) {
                    if (r.data < minNode.data) {
                        minNode = r;
                    }
                    r = r.next;
                }
                // Swap data
                int temp = curr.data;
                curr.data = minNode.data;
                minNode.data = temp;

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
        selectionSort(head);
        System.out.println("Sorted Linked List:");
        printLL(head);
    }
}
