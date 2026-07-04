class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class ArrangeDescendingOrder {

    public int size = 0;
    node head, tail;

    ArrangeDescendingOrder() {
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

    public boolean checkDescendingOrder() {
        node curr = head;
        if (head == null) {
            System.out.println("The Linked List is Empty");
            return false;
        }
        while (curr.next != null) {
            if (curr.data < curr.next.data) {
                System.out.println("The Linked List is not in Descending order");
                return false;
            }
            curr = curr.next;
        }
        System.out.println("The Linked List is in Descending order");
        return true;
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
        ArrangeDescendingOrder obj = new ArrangeDescendingOrder();
        obj.addAtEnd(5);
        obj.addAtEnd(4);
        obj.addAtEnd(3);
        obj.addAtEnd(2);
        obj.addAtEnd(1);
        obj.printLL();
        obj.checkDescendingOrder();
    }
}
