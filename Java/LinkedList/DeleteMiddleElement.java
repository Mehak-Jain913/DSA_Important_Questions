//If total number of elements in a linked list is odd, then the middle element is the (n/2 + 1)th element.
class node {
    int data; 
    node next; 
    node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class DeleteMiddleElement {
    public int size=0; 
    node head, tail;
    DeleteMiddleElement() {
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

    public void getSize(){
        node curr=head;
        while(curr!=null){
            size++;
            curr=curr.next;
        }
        System.out.println("The Size of the Linked List is: "+ size);
    }

    public void deleteMiddle(){
        if (head == null || head.next == null) {
            System.out.println("The Linked List is Empty or has only one element");
            return;
        }
        
        node slow = head;
        node fast = head;
        node prev = null;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        if (prev != null) {
            prev.next = slow.next; // remove the middle node
            System.out.println("Deleted middle element: " + slow.data);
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

    public static void main(String args[]){
        DeleteMiddleElement obj=new DeleteMiddleElement();
        obj.addAtEnd(1);
        obj.addAtEnd(2);
        obj.addAtEnd(3);
        obj.addAtEnd(4);
        obj.addAtEnd(5);
        obj.printLL();
        obj.deleteMiddle();
        obj.printLL();
    }
}
