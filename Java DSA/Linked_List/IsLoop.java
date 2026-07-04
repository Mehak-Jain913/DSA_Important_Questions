class Node {
  int data;
  Node next;

  Node(int data) {
    this.data = data;
    this.next = null;
  }
}

public class IsLoop {
  Node head = null;
  int size = 0;

  public void addAtFirst(int data) {
    Node temp = new Node(data);
    if (head == null) {
      head = temp;
    } else {
      temp.next = head;
      head = temp;
    }
  }

  public void addAtLast(int data) {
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

  public void isLoop() {
    Node turtle = head;
    Node hare = head;
    while (hare.next != null && hare.next.next != null) {
      turtle = turtle.next;
      hare = hare.next.next;
      if (hare== turtle) {
        System.out.println("The Loop is present!");
        break;
      }
    }
    System.out.println("The Loop is not present!");
  }

  public void printLL() {
    if (head == null) {
      System.out.println("The Linked List is Empty");
      return;
    } else {
      Node curr = head;
      while (curr != null) {
        System.out.print(curr.data + " -> ");
        curr = curr.next;
        size++;
      }
      System.out.println("null");
      System.out.println("The size is : " + size);
    }
  }

  public static void main(String[] args) {
    IsLoop list = new IsLoop();
    list.addAtFirst(2);
    list.addAtFirst(1);
    list.addAtLast(3);
    list.addAtLast(4);
    list.addAtLast(5);
    list.addAtLast(6);
    list.printLL();
    list.isLoop();
  }
}

// 1->2->3->4->5->6->1