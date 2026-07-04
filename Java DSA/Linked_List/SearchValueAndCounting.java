class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SearchValueAndCounting  {
    Node head = null;

    public void addAtBeg(int data) {
        Node temp = new Node(data);
        if (head == null) {
            head = temp;
        } else {
            temp.next = head;
            head = temp;
        }
    }

    public void addAtPosition(int data, int pos) {
        Node temp = new Node(data);
        Node curr = head;
        if (head == null) {
            head = temp;
        } else {
            for (int i = 1; i < pos - 1; i++) {
                curr = curr.next;
            }
            temp.next = curr.next;
            curr.next = temp;
        }
    }

    public void update(int data, int pos) {
        Node curr = head;
        if (head == null) {
            System.out.println("There is Nothing to update");
        } else {
            for (int i = 1; i < pos; i++) {
                curr = curr.next;
            }
            curr.data = data;
        }
    }

    public void deleteAtPosition(int pos) {
        Node curr = head;
        if (head == null) {
            System.out.println("The List is Empty!");
        } else if (head.next == null) {
            head = null;
        } else {
            for (int i = 1; i < pos - 1; i++) {
                curr = curr.next;
            }
            curr.next = curr.next.next;
        }
    }

    public void search(int key){
        Node curr=head;
        boolean isFound=false;
        if(head==null){
            System.out.println("There is Nothing to search!");
        }else{
            while(curr!=null){
                if(curr.data==key){
                    isFound=true;
                    break;
                }
                curr=curr.next;
            }
            if(!isFound){
                System.out.println("A Key is not Found!");
            }else{
                System.out.println("A Key is Found!");
            }
        }
    }

    public void size(){
        int size=0;
        if(head==null){
            System.out.println("The List is Empty!");
        }else{
            Node curr=head;
            while(curr!=null){
                size++;
                curr=curr.next;
            }
        }
        System.out.println("The size of Linked List is : "+size);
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
       SearchValueAndCounting  List = new SearchValueAndCounting ();
        List.addAtBeg(5);
        List.addAtBeg(4);
        List.addAtBeg(3);
        List.addAtBeg(2);
        List.addAtBeg(1);
        List.addAtPosition(6, 5);
        List.addAtPosition(7, 6);
        List.printLL();
        List.deleteAtPosition(6);
        List.printLL();
        List.update(7, 6);
        List.printLL();
        List.search(7);
        List.search(8);
        List.size();
    }
}

