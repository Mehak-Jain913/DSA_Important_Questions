public class demo {

    // Global Variables
    static int front = -1, rear = -1;
    static final int MAX_SIZE_Q = 100;
    static int[] queue = new int[MAX_SIZE_Q];

    // Method to add elements to the queue
    public static void enqueue(int data) {
        // Check if the queue is full
        if (rear == MAX_SIZE_Q - 1) {
            System.out.println("Queue is Full");
        } else {
            // If the queue is empty
            if (front == -1) {
                front = rear = 0;
            } else {
                rear++;
            }
            // to place data on rear index (end)
            queue[rear] = data;
        }
    }

    // Method to remove and return elements from the queue
    public static int dequeue() {
        // check if queue is empty
        if (front == -1) {
            System.out.println("Queue is empty, cannot perform dequeue operation.");
            return -1;
        } else {
            int item = queue[front];
            front++;
            // Reset the queue if it's empty after dequeue
            if (front > rear) {
                front = rear = -1;
            }
            return item;
        }
    }

    // Method to get the current size of the queue
    public static int getSize() {
        if (front == -1) {
            return 0;
        }
        return (rear - front + 1);
    }

    public static void traverse() {
        while (front != -1) {
            System.out.print(dequeue() + " ");
        }
        System.out.println();
    }

    public static int getFront() {
        int data = -1;
        if (front != -1) {
            data = queue[front];
        }
        return data;
    }

    public static int getRear() {
        int data = -1;
        if (front != -1) {
            data = queue[rear];
        }
        return data;
    }

    // Main method to test the queue
    public static void main(String[] args) {
        enqueue(10);
        enqueue(20);
        enqueue(30);

        System.out.println("Size of queue is " + getSize()); // 3
        System.out.println("Data present at front of queue is " + dequeue()); // 10

        System.out.println("Front data = " + getFront()); // 20
        System.out.println("Rear data = " + getRear()); // 30

        traverse(); // 20 30

        System.out.println("Size of queue is " + getSize()); // 0
    }
}

/*
 * 
 * [Amazon]
 * 
 * WAA to convert given stack into queue by using only the operations of stack.
 * 
 * WAA to convert given queue into stack by using only the operations of queue.
 * 
 */
