public class BinaryToDecimal {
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

    public static int binaryToDecimal(int[] stack) {
        int count = 0;
        int sum = 0;
        while (top != -1) {
            int item = pop();
            sum = sum + item * (int) Math.pow(2, count);// in java ,c++->for type casting ->(int) and in python we use
                                                        // int function int();
            count++;
        }
        return sum;
    }

    public static void main(String args[]) {
        push(1);
        push(1);
        push(1);
        push(1);
        int decimal = binaryToDecimal(stack);
        System.out.println("The decimal number is : " + decimal);
    }
}
