public class StackOperation {

    // Global Variables
    static int top = -1;
    static final int MAX_SIZE = 100;
    static int[] stack = new int[MAX_SIZE];

    // Push method to insert data into the stack
    public static void push(int data) {
        if (top == MAX_SIZE - 1) {
            System.out.println("Stack is full");
        } else {
            top++;
            stack[top] = data;
        }
    }

    // Pop method to remove data from the stack
    public static int pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            int item = stack[top];
            top--;
            return item;
        }
    }

    // Peek method to view the top element of the stack
    public static int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            return stack[top];
        }
    }

    // Search method to find an element in the stack
    public static void search(int data) {
        int temp;
        while (top != -1) {
            temp = pop();
            if (temp == data) {
                System.out.println("Data is found");
                return;
            }
        }
        System.out.println("Data is not found");
    }

    // Size method to return the current size of the stack
    public static int size() {
        return top + 1;
    }

    // Method to convert a decimal number to binary using stack
    public static void decimalToBinary(int n) {
        while (n > 0) {
            push(n % 2);
            n = n / 2;
        }
        StringBuilder str = new StringBuilder();
        while (top != -1) {
            str.append(pop());
        }
        System.out.println("Binary number is " + str);
    }

    // Main method to test the functionalities
    public static void main(String[] args) {

        push(1);
        push(2);
        push(3);
        System.out.println("Size = " + size());
        System.out.println(pop());
        System.out.println("Size = " + size());
        System.out.println(peek());
    }
}