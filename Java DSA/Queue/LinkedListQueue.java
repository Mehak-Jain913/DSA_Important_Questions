// Node class to represent each element in the queue
class Node {
    int data;
    Node next;

    // Constructor to initialize node
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Queue implementation using Linked List
public class LinkedListQueue {

    private Node front = null; // points to the first element
    private Node rear = null; // points to the last element
    private int size = 0; // tracks total elements in queue

    // Check if queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Insert element into queue (enqueue)
    public void enqueue(int data) {
        Node newNode = new Node(data);

        if (isEmpty()) {
            front = newNode; // first node becomes both front and rear
            rear = newNode;
        } else {
            rear.next = newNode; // link new node after last node
            rear = newNode; // update rear to new node
        }

        size++;
        System.out.println(data + " enqueued");
    }

    // Remove element from queue (dequeue)
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.println(front.data + " dequeued");

        front = front.next; // move front pointer ahead
        size--;

        // If queue becomes empty, reset rear as well
        if (front == null) {
            rear = null;
        }
    }

    // Show first element without removing it
    public void peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Front element: " + front.data);
        }
    }

    // Return current size of queue
    public int size() {
        return size;
    }

    // Clear all elements from queue
    public void clear() {
        front = null;
        rear = null;
        size = 0;
        System.out.println("Queue cleared");
    }

    // Display all queue elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.print("Queue elements: ");
        Node current = front;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println(); // newline
    }

    // Main method for testing queue operations
    public static void main(String[] args) {
        LinkedListQueue queue = new LinkedListQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();
        queue.peek();

        queue.dequeue();
        queue.display();

        System.out.println("Size: " + queue.size());

        queue.clear();
        queue.display();
    }
}
