class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class CircularLinkedList {
    Node head, tail = null;

    public void addAtFirst(int data) {
        Node temp = new Node(data);
        if (head == null) {
            head = temp;
            tail = temp;
            tail.next = head;
        } else {
            temp.next = head;
            head = temp;
            tail.next = head;
        }
    }

    public void addAtLast(int data) {
        Node temp = new Node(data);
        if (head == null) {
            head = temp;
            tail = temp;
            tail.next = head;
        } else {
            tail.next = temp;
            tail = temp;
            temp.next = head;
        }
    }

    public void deleteAtFirst() {
        if (head == null) {
            System.out.println("The List is Empty!");
            return;
        } else if (head.next == tail) {
            head = tail = null;
        } else {
            head = head.next;
            tail.next = head;
        }
    }

    public void deleteLast(){
        Node curr=head;
        if (head == null) {
            System.out.println("The List is Empty!");
            return;
        } else if (head.next == tail) {
            head = tail = null;
        }else{
            while(curr.next.next!=head){
                curr=curr.next;
            }
            tail=curr;
            tail.next=head;
        }
    }

    public void printLL() {
        Node curr = head;
        if (head == null) {
            System.out.println("The List is Empty!");
            return;
        } else {
            do {
                System.out.print(curr.data + "->");
                curr = curr.next;
            } while (curr != head);
            System.out.println("(back to head)");
        }
    }

    public static void main(String[] args) {
        CircularLinkedList List = new CircularLinkedList();
        List.addAtFirst(5);
        List.addAtFirst(4);
        List.addAtFirst(3);
        List.addAtFirst(2);
        List.addAtFirst(1);
        List.printLL();
        List.deleteAtFirst();
        List.printLL();
        List.addAtLast(6);
        List.printLL();
        List.deleteLast();
        List.printLL();
    }
}
