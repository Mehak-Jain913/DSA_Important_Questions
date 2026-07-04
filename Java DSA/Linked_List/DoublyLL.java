class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class DoublyLL {
    Node head = null;

    public void addAtStart(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void addAtLast(int data) {
        Node newNode = new Node(data);
        Node curr = head;
        if (head == null) {
            head = newNode;
        } else {
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.next = newNode;
            newNode.prev = curr;
        }
    }

    public void addAtPosition(int data, int pos) {
        Node newNode = new Node(data);
        Node curr = head;
        if (head == null) {
            head = newNode;
        } else {
            for (int i = 1; i < pos; i++) {
                curr = curr.next;
            }
            curr.prev.next = newNode;
            newNode.prev = curr.prev;
            newNode.next = curr;
            curr.prev = newNode;
        }
    }

    public void deleteAtFirst() {
        if (head == null) {
            System.out.println("The List is Empty!");
            return;
        } else if (head.next == null) {
            head = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    public void deleteAtLast() {
        if (head == null) {
            System.out.println("The List is Empty!");
            return;
        } else if (head.next == null) {
            head = null;
        } else {
            Node curr = head;
            while (curr.next != null) {
                curr = curr.next;
            }
            curr.prev.next = null;
        }
    }

    public void deleteAtPosition(int pos) {
        Node curr = head;
        if (head == null) {
            System.out.println("The List is Empty!");
            return;
        } else if (head.next == null) {
            head = null;
        } else {
            for (int i = 1; i < pos; i++) {
                curr = curr.next;
            }
            curr.prev.next = curr.next;
            curr.next.prev = curr.prev;
        }
    }

    public void printLL() {
        Node curr = head;
        if (head == null) {
            System.out.println("The List is Empty!");
            return;
        } else {
            while (curr != null) {
                System.out.print(curr.data + "->");
                curr = curr.next;
            }
            System.out.println("null");
        }
        // System.out.println(head.next.next.prev.data);
    }

    public static void main(String[] args) {
        DoublyLL List = new DoublyLL();
        List.addAtStart(4);
        List.addAtStart(3);
        List.addAtStart(2);
        List.addAtStart(1);
        List.addAtLast(5);
        List.deleteAtFirst();
        List.printLL();
        List.deleteAtLast();
        List.printLL();
        List.addAtPosition(50, 2);
        List.printLL();
        List.deleteAtPosition(2);
        List.printLL();
    }
}

/*
 * Here’s why you cannot directly use head in main:
 * 
 * head is not static
 * The main method is static.
 * head is an instance variable of the class DoublyLL.
 * A static method cannot directly access instance variables, because instance
 * variables belong to an object, not the class itself.
 */

/*
 * A concrete class is just a normal class that has complete implementations for
 * all its methods.
 * It is not abstract, so you can create objects of it.
 */