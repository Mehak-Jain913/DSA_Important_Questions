class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Palindrome {
    public int size = 0;
    node head, tail;

    Palindrome() {
        head = tail = null;
    }

    public void addAtEnd(int data) {
        node temp = new node(data);
        if (head == null) {
            head = tail = temp;
        } else {
            tail.next = temp;
            tail = temp;
        }
    }

    public node reverse(node middle) {
        if (head == null || head.next == null) {
            System.out.println("The Linked List is Empty or has only one element, no need to reverse.");
            return head;
        }
        node previous = null;
        node current = head;
        while (current != null) {
            node nextNode = current.next;
            current.next = previous;
            previous = current;
            current = nextNode;
        }
        return previous; // New head of the reversed list
    }

    public node findMiddle() {
        node turtle = head;
        node hare = head;
        while (hare != null && hare.next != null) {
            turtle = turtle.next;
            hare = hare.next.next;
        }
        return turtle;
    }

    public boolean isPalindrome() {
        if (head == null || head.next == null) {
            return true; // Empty list or single element is a palindrome
        }

        node middle = findMiddle();
        node reversedSecondHalf = reverse(middle.next);

        node firstHalf = head;
        node secondHalf = reversedSecondHalf;

        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data) {
                return false; // Not a palindrome
            }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }
        return true; // Is a palindrome
    }

    public void checkPalindrome() {
        if (isPalindrome()) {
            System.out.println("The Linked List is a Palindrome");
        } else {
            System.out.println("The Linked List is not a Palindrome");
        }
    }

    public void printLL() {
        node curr = head;
        if (head == null) {
            System.out.println("The Linked List is Empty");
        }
        while (curr != null) {
            System.out.print(curr.data + "->");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String args[]) {
        Palindrome obj = new Palindrome();
        obj.addAtEnd(1);
        obj.addAtEnd(2);
        obj.addAtEnd(3);
        obj.addAtEnd(4);
        obj.addAtEnd(5);
        obj.printLL();
        obj.checkPalindrome();
    }
}
