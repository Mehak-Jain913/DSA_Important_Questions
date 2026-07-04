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

public class DoublyCircularLL {

    Node head = null;
    Node tail = null;

    public void addAtLast(int data) {
        Node temp = new Node(data);
        if (head == null) {
            head = temp;
            tail = temp;
            head.next = head;
            head.prev = head;
        } else {
            temp.prev = tail;
            temp.next = head;
            tail.next = temp;
            head.prev = temp;
            tail = temp;
        }
    }

    public void addAtStart(int data) {
        Node temp = new Node(data);
        if (head == null) {
            head = temp;
            tail = temp;
            head.next = head;
            head.prev = head;
        } else {
            temp.next = head;
            temp.prev = tail;
            head.prev = temp;
            tail.next = temp;
            head = temp;
        }
    }

    public void deleteFirst(){
        if(head==null){
            System.out.println("Nothing to Remove");
            return;
        }else{
            head.next.prev=tail;
            head=head.next;
            tail.next=head;
        }
    }

    public void deleteLast(){
        if(head==null){
            System.out.println("Nothing to Remove");
            return;
        } else{
           tail=tail.prev ;
           tail.next=head;
           head.prev=tail;
        }
    }

    public void printLL() {
        if (head == null) {
            System.out.println("The List is Empty");
        } else {
            Node curr = head;
            do {
                System.out.print(curr.data + " -> ");
                curr = curr.next;
            } while (curr != head);
            System.out.println("Return Back to Head");
        }
    }

    public static void main(String[] args) {
        DoublyCircularLL list = new DoublyCircularLL();
        list.addAtStart(2);
        list.addAtStart(1);
        list.addAtLast(3);
        list.addAtLast(4);
        list.addAtLast(5);
        list.printLL();
        list.deleteFirst();
        list.printLL();
        list.deleteLast();
        list.printLL();
    }
}
