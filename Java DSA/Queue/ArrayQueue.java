public class ArrayQueue {

    private int MAX_SIZE = 100;
    private int front = -1;
    private int rear = -1;
    private int[] queue = new int[MAX_SIZE];

    // Check if queue is empty
    public boolean isEmpty() {
        return (front == -1 && rear == -1);
    }

    // Check if queue is full
    public boolean isFull() {
        return (rear == MAX_SIZE - 1);
    }

    // Insert element
    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        if (isEmpty()) {
            front = 0;
            rear = 0;
        } else {
            rear++;
        }
        queue[rear] = data;
        System.out.println(data + " enqueued");
    }

    // Remove element
    public void dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.println(queue[front] + " dequeued");

        if (front == rear) {
            front = -1;
            rear = -1;
        } else {
            front++;
        }
    }

    // View front element
    public void peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Front element: " + queue[front]);
        }
    }

    // Display queue elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }

        System.out.print("Queue elements: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }

    // Get total number of elements
    public int size() {
        if (isEmpty()) return 0;
        return rear - front + 1;
    }

    // Clear the queue
    public void clear() {
        front = -1;
        rear = -1;
        System.out.println("Queue cleared");
    }

    // Testing methods
    public static void main(String[] args) {
        ArrayQueue queue = new ArrayQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.display();
        queue.peek();
        System.out.println("Queue size: " + queue.size());
        queue.dequeue();
        queue.display();
        queue.dequeue();
        queue.dequeue();
        queue.dequeue(); // Checking empty state
        queue.clear();
    }
}
