    class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class DeleteDuplicates{

    public int size = 0;
    node head, tail;

    DeleteDuplicates() {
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

    public void arrangeInDescendingOrder() {
        if (head == null) {
            System.out.println("The Linked List is Empty");
            return;
        }
        node curr = head;
        while (curr != null) {
            node nextNode = curr.next;
            while (nextNode != null) {
                if (curr.data < nextNode.data) {
                    int temp = curr.data;
                    curr.data = nextNode.data;
                    nextNode.data = temp;
                }
                nextNode = nextNode.next;
            }
            curr = curr.next;
        }
    }

    public void deleteDuplictes(){
        if (head == null){
            System.out.println("The Linked List is Empty");
            return;
        }
        node curr=head;
        while (curr != null && curr.next != null) {
            if (curr.data == curr.next.data) {
                // Skip the duplicate node
                curr.next = curr.next.next;
            } else {
                curr = curr.next; // Move to the next node
            }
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
        DeleteDuplicates obj = new DeleteDuplicates();
        obj.addAtEnd(5);
        obj.addAtEnd(8);
        obj.addAtEnd(5);
        obj.addAtEnd(2);
        obj.addAtEnd(6);
        obj.addAtEnd(8);
        obj.addAtEnd(3);
        obj.addAtEnd(3);
        obj.addAtEnd(2);
        obj.addAtEnd(20);
        obj.addAtEnd(20);
        obj.addAtEnd(20);
        obj.printLL();
        obj.arrangeInDescendingOrder() ;
        obj.printLL();
        obj.deleteDuplictes();
        obj.printLL();
    }
}
