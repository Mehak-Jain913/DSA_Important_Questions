class node {
    int data;
    node next;
    node prev;
}

public class DoublyLinkedList {
    public node head;
    public node tail;

    DoublyLinkedList() {
        head = null;
        tail = null;
    }

    public void insertAtEnd(int data) {
        node newNode = new node();
        if (head == null) {
            newNode.data = data;
            newNode.next = null;
            newNode.prev = null;
            head = newNode;
            tail = newNode;
        } else {
            newNode.data = data;
            newNode.next = null;
            newNode.prev = head;
            head.next = newNode;
            tail = newNode;
        }
    }

    public void insertAtBeginning(int data) {
        node newNode = new node();
        if (head == null) {
            newNode.data = data;
            newNode.next = null;
            newNode.prev = null;
            head = newNode;
            tail = newNode;
        } else {
            newNode.data = data;
            newNode.next = head;
            head.prev = newNode;
            newNode.prev = null;
            head = newNode;
        }
    }

    public void deleteFromStart() {
        if (head == null) {
            System.out.println("List is empty, nothing to delete.");
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
            System.out.println("Deleted the first element from the list.");
        }
    }

    public void deleteFromEnd() {
        if (tail == null) {
            System.out.println("List is empty, nothing to delete");
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
            System.out.println("Deleted the last element from the list.");
        }
    }

    public Boolean palindrome() {
        if (head == null) {
            System.out.println("List is empty, cannot check for palindrome.");
            return false;
        }
        node front = head;
        node back = tail;
        while (front != null && back != null) {
            if (front.data != back.data) {
                return false;
            }
            if (front == back || front.next ==back) {       
                return true;
            }
            front = front.next;
            back = back.prev;
        }
        return true;
    }

    public void checkPalindrome(){
        if(palindrome()){
            System.out.println("The List is Palindrome");
        }else{
            System.out.println("The List is not Palindrome");
        }
    }

    public void display() {
        node current = head;
        while (current != null) {
            System.out.print(current.data + "<=>");
            current = current.next;
        }
        System.out.print("null\n");
    }

    public void displayreverse() {
        node current = tail;
        while (current != null) {
            System.out.print(current.data + "<=>");
            current = current.prev;
        }
        System.out.print("null\n");
    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        int count = 0;
        node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public void clear() {
        head = null;
        tail = null;
        System.out.println("List cleared");
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertAtEnd(1);
        list.insertAtEnd(2);
        list.insertAtBeginning(3);
        list.insertAtBeginning(4);
        System.out.println("The List is:");
        list.display();
        list.checkPalindrome();
        System.out.println("The Reverse of the list is:");
        list.displayreverse();
        list.deleteFromEnd();
        list.deleteFromStart();
        System.out.println("size of list:" + list.size());
        list.display();
    }
}
