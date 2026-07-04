class Node {
   int data;
   Node next;

   Node(int data) {
      this.data = data;
      this.next = null;
   }
}

public class AtPosition {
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

   public void deleteAtPosition(int pos){
      Node curr=head;
      if(head==null){
         System.out.println("The List is Empty!");
      }else if(head.next==null){
         head=null;
      }else{
         for(int i=1;i<pos-1;i++){
            curr=curr.next;
         }
         curr.next=curr.next.next;
      }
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
      AtPosition List = new AtPosition();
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
   }
}
