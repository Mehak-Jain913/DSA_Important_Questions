class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class DeleteNthNodeFromLast {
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

    public void deleteFromLast(int n) {
        // n>0
        int size = 0;
        Node curr = head;
        while (curr != null) {
            size++;
            curr = curr.next;
        }
        if (head == null) {
            System.out.println("There is Nothing to delete");
        } else if (head.next == null) {
            head = null;
        } else if (n == size) {
            head = head.next;
        }
        System.out.println("The Size Of Linked List is : " + size);
        int deleteFromStart = size - n;
        Node prev = head;
        int i = 1;
        while (i < deleteFromStart) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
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
        DeleteNthNodeFromLast list = new DeleteNthNodeFromLast();
        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        list.addLast(4);
        list.addLast(5);
        list.printLL();
        list.deleteFromLast(2);
        list.printLL();
    }
}
