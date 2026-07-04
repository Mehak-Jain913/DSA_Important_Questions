// Que-find minimum element of stack in O(1) Time Complexity.

public class AmazonQues {
    public static int top = -1;
    public static final int MAX_SIZE = 100;
    public static int[] stack = new int[MAX_SIZE];
    public static int minimum = Integer.MAX_VALUE;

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

    public static void main(String args[]) {
        push(9);
        push(2);
        push(3);
        push(5);
        while (top != -1) {
            int item = pop();
            if (item < minimum) {
                minimum = item;
            }
        }
        System.out.println("The minimum element is : " + minimum);
    }
}
