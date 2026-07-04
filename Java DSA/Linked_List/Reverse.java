class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Reverse {
    static Node head = null;

    public void addLast(int data) {
        Node temp = new Node(data);
        if (head == null) {
            head = temp;
        } else {
            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = temp;
        }
    }

    // Iterative reverse
    public void reverse() {
        if (head == null) {
            System.out.println("The List is Empty , There is Nothing to Reverse");
            return;
        }

        Node prev = null, curr = head;
        while (curr != null) {
            Node after = curr.next;
            curr.next = prev;
            prev = curr;
            curr = after;
        }
        head.next = null;
        head = prev; // update head
    }

    // Recursive reverse
    public Node reverseRecursive(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    public void printLL() {
        Node curr = head;
        if (head == null) {
            System.out.println("The List is Empty");
            return;
        }
        while (curr != null) {
            System.out.print(curr.data + "->");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Reverse list = new Reverse();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.printLL(); // Original
        list.reverse(); // Iterative reverse
        list.printLL();
        head = list.reverseRecursive(head); // Recursive reverse, update head
        list.printLL();
    }
}

/*
 * Space Complexity=O(1)
 * Time Complexity=O(n)
 */

// In c++->NULL
// In Java->null

/*
 * Example walkthrough: List = 1->2->3->null
 * 
 * Call stack:
 * 
 * reverseRecursive(1) → calls reverseRecursive(2)
 * 
 * reverseRecursive(2) → calls reverseRecursive(3)
 * 
 * reverseRecursive(3) → returns 3 (base case)
 * 
 * Now unwinding:
 * 
 * reverseRecursive(2)
 * 
 * newHead = 3
 * 
 * 2.next.next = 2 → makes 3->2
 * 
 * 2.next = null → breaks old 2->3
 * 
 * return 3
 * 
 * reverseRecursive(1)
 * 
 * newHead = 3
 * 
 * 1.next.next = 1 → makes 2->1
 * 
 * 1.next = null → breaks old 1->2
 * 
 * return 3
 * 
 * Final list: 3->2->1->null
 */
