class Node {
    int data; // data variable is a private variable->Stores the data of the node
    Node next; // reference variable->Stores the address of the next node

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

/*
 * one class (like SLL) cannot directly access private members of another class
 * (like Node) unless it's allowed explicitly.
 * 
 * You did not actually declare data and next as private — they are
 * default/package-private, which means:
 * Classes in the same package can access them.
 * So SLL can access Node's data and next directly.
 */

/*
 * To strictly make data private and next private, you can use getters and
 * setters in the Node class.
 * However, in this case, since SLL is in the same package as Node, it can
 * access them directly without getters and setters.
 * 
 * class Node {
 * private int data;
 * private Node next;
 * }
 * 
 * Now SLL cannot access data or next directly. To allow access safely, you must
 * use getters and setters, like this:
 */

public class SLL {
    public int size=0; // size variable to keep track of the number of nodes in the linked list
    // head and tail are reference variables that point to the first and last nodes of the linked
    Node head, tail;

    SLL() {
        head = tail = null;
    }

    public void addAtBeg(int data) {
        Node temp = new Node(data);// create a new node or object of Node class
        // if the linked list is empty, then head and tail will point to the new node
        if (head == null) {
            head = tail = temp;
        } else {
            temp.next = head;
            head = temp;
        }
    }

    public void addAtEnd(int data) {
        Node temp = new Node(data);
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
        Node secondLast = head;
        Node Last = head.next;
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

    public void getSize(){
        Node curr=head;
        while(curr!=null){
            size++;
            curr=curr.next;
        }
        System.out.println("The Size of the Linked List is: "+ size);
    }

    public void printLL() {
        Node curr = head;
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
        SLL obj = new SLL();

        obj.addAtBeg(10);
        obj.addAtBeg(9);
        obj.addAtBeg(8);
        obj.addAtEnd(11);
        obj.addAtEnd(12);
        obj.printLL();
        // obj.getSize();
        obj.delFirst();
        obj.printLL();
        // obj.getSize();
        obj.delLast();
        obj.printLL();
        obj.getSize();
    }
}