class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class BasicOperationsLinkedList {
    node head, tail;

    BasicOperationsLinkedList() {// non parameterized Constructor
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

    public void deleteFirst() {
        if (head == null) {
            System.out.println("The Linked List is Empty");
        } else {
            head = head.next;
        }
    }

    public void deleteLast() {
        node secondlast = head;
        node last = head.next;
        if (head == null) {
            System.out.println("The Linked List is Empty");
        } else if (head.next == null) {
            head = tail = null;

        } else {
            while (last.next != null) {
                last = last.next;
                secondlast = secondlast.next;
            }
            secondlast.next = null;
            tail = secondlast;

        }
    }

    public void getSize() {
        int size = 0;
        node curr = head;
        while (curr != null) {
            size++;
            curr = curr.next;
        }
        System.out.println("The Size of Linked List is : " + size);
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

    public static void main(String[] args) {
        BasicOperationsLinkedList obj = new BasicOperationsLinkedList();
        obj.addAtBeg(2);
        System.out.println();
        obj.addAtBeg(3);
        obj.addAtBeg(4);
        obj.addAtBeg(5);
        obj.addAtEnd(1);
        obj.printLL();
        obj.getSize();
        obj.deleteFirst();
        obj.deleteLast();
        obj.printLL();
        obj.getSize();
    }
}

// #For Memory free

// In Java , There is a Garbage Collector

// In C , There is a free()

/*
 * int* p = new int; // Allocate memory for a single integer
 * delete p; // Deallocate the memory
 * p = nullptr; // Good practice to set pointer to nullptr after deletion
 */

/*
 * int* arr = new int[10]; // Allocate memory for an array of 10 integers
 * delete[] arr; // Deallocate the array memory
 * arr = nullptr;
 */

// paradigm->a way to write a program
// In Python And Java there is a pass by reference
// In C there is a malloc() for memory allocation