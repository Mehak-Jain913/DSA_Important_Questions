    class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class DetectingCycle {

    public int size = 0;
    node head, tail;

    DetectingCycle() {
        head = tail = null;
    }

    public void addAtBeg(int data) {
        node temp = new node(data);
        if (head == null) {
            head = tail = temp;
        } else {
            temp.next = head;
            head = temp;
        }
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

    public void delFirst() {
        if (head == null) {
            System.out.println("The Linked List is Empty");
        }

        head = head.next;
    }

    public void delLast() {
        node secondLast = head;
        node Last = head.next;
        if (head == null) {
            System.out.println("The Linked List is Empty");
        } else if (head.next == null) {
            head = tail = null;
        } else {
            while (Last.next != null) {
                secondLast = secondLast.next;
                Last = Last.next;
            }
            secondLast.next = null;
            tail = secondLast;
        }
    }

    public void getSize() {
        node curr = head;
        while (curr != null) {
            size++;
            curr = curr.next;
        }
        System.out.println("The Size of the Linked List is: " + size);
    }

    public boolean checkCycle() {
        if (head == null) {
            System.out.println("The Linked List is Empty");
            return false;
        }
        node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                System.out.println("Cycle detected in the Linked List");
                return true; // Cycle detected
            }
        }
        System.out.println("No cycle detected in the Linked List");
        return false; // No cycle
    }

    public void resolveCycle() {
        if (head == null) {
            System.out.println("The Linked List is Empty");
            return;
        }
        node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                // Cycle detected, now find the start of the cycle
                node entry = head;
                while (entry.next != slow.next) {
                    entry = entry.next;
                    slow = slow.next;
                }
                slow.next = null; // Break the cycle
                System.out.println("Cycle starts at node with data: " + slow.next.data);
                System.out.println("Cycle resolved in the Linked List");
                return; // Cycle resolved
            }
        }
        System.out.println("No cycle to resolve in the Linked List");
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
        DetectingCycle obj = new DetectingCycle();
        obj.addAtEnd(5);
        obj.addAtEnd(4);
        obj.addAtEnd(3);
        obj.addAtEnd(2);
        obj.addAtEnd(1);
        obj.printLL();
        obj.checkCycle();
    }
}
