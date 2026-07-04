public class DecimalToBinary {
    public static int top = -1;
    public static final int MAX_SIZE = 100;
    public static int[] stack = new int[MAX_SIZE];

    public static void push(int data) {
        if (top == MAX_SIZE - 1) {
            System.out.println("The stack is full");
        } else {
            top++;
            stack[top] = data;
        }
    }

    public static int pop() {
        if (top == -1) {
            System.out.println("The stack is empty");
            return -1;
        } else {
            int item = stack[top];
            top--;
            return item;
        }
    }

    public static int peek() {
        if (top == -1) {
            System.out.println("The stack is empty");
            return -1;
        } else {
            return stack[top];
        }
    }

    public static void decimalToBinary(int n) {
        while (n > 0) {
            push(n % 2);
            n /= 2;
        }
        StringBuilder binary = new StringBuilder();
        while (top != -1) {
            binary.append(pop());
        }
        System.out.println("The Binary Number is " + binary);
    }

    public static void main(String args[]) {
        decimalToBinary(7);
    }
}