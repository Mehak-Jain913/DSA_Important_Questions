class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Palindrome {
    // For Even Number of Nodes As well as For Odd Number of Nodes.
    // Space Complexity=O(1)

    Node head = null;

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

    public Node findMiddle() {
        // hare and turtle approach || slow and fast approach
        Node turtle = head;
        Node hare = head;
        while (hare != null && hare.next != null) {
            hare = hare.next.next;
            turtle = turtle.next;
        }
        return turtle;
    }

    public Node reverse(Node head) {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node after = curr.next;
            curr.next = prev;
            prev = curr;
            curr = after;
        }
        return prev;
    }

    public boolean checkPalindrome() {
        Node firstLastNode = findMiddle();
        Node SecondStartNode = reverse(firstLastNode.next);
        Node firstStartNode = head;
        while (SecondStartNode != null) {
            if (firstStartNode.data != SecondStartNode.data) {
                return false;
            }
            firstStartNode = firstStartNode.next;
            SecondStartNode = SecondStartNode.next;
        }
        return true;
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
        Palindrome list = new Palindrome();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(2);
        list.addLast(1);
        list.printLL();
        if (list.checkPalindrome() == true) {
            System.out.println("The Given Linked List is Palindrome");
        } else {
            System.out.println("The Given Linked List is not a Palindrome");
        }
    }
}
