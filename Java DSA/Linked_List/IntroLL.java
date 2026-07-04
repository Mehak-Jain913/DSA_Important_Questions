class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class IntroLL {
    public static void main(String[] args) {

        node head = new node(12);
        System.out.print(head.data);
        System.out.print("->");
        node one = new node(13);
        System.out.print(one.data);
        System.out.print("->");
        node two = new node(14);
        System.out.print(two.data);
        System.out.print("->");
        System.out.print("null");

    }
}
