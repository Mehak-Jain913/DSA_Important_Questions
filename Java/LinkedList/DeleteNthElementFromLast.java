class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class DeleteNthElementFromLast {
    public int size = 0;
    node head, tail;

    DeleteNthElementFromLast() {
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

    public void DeleteElementFromLast(int n) {
        if (head == null || n <= 0) {
            System.out.println("Invalid operation: The list is empty or n is not positive.");
            return;
        }
        if (head.next == null && n == 1) {
            head = tail = null;
            return;
        }
        int length = 0;
        node curr = head;
        while (curr != null) {
            length++;
            curr = curr.next;
        }
        if (length == n) {
            head = head.next;
            return;
        }
        int i = 1;
        node current = head;
        while (i < length - n) {
            current = current.next;
            i++;
        }
        current.next = current.next.next;
    }

    public static void main(String args[]) {
        DeleteNthElementFromLast obj = new DeleteNthElementFromLast();
        obj.addAtEnd(1);
        obj.addAtEnd(2);
        obj.addAtEnd(3);
        obj.addAtEnd(4);
        obj.addAtEnd(5);
        obj.printLL();
        obj.DeleteElementFromLast(5);
        obj.printLL();
    }
}
