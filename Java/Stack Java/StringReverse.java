public class StringReverse {

    // Global Variables
    static int top = -1;
    static final int MAX_SIZE = 100;
    static char[] stack = new char[MAX_SIZE];

    // Push method to insert data into the stack
    public static void push(char data) {
        if (top == MAX_SIZE - 1) {
            System.out.println("Stack is full");
        } else {
            top++;
            stack[top] = data;
        }
    }

    // Pop method to remove data from the stack
    public static char pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return '\0';
        } else {
            char item = stack[top];
            top--;
            return item;
        }
    }

    // Peek method to view the top element of the stack
    public static char peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return '\0';
        } else {
            return stack[top];
        }
    }

    public static void main(String args[]) {
        String s = "Mehak";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            push(ch);
        }
        StringBuilder sb = new StringBuilder();
        while (top != -1) {
            char item = pop();
            sb.append(item);
        }
        System.out.println("The Reverse String is : "+sb);
    }
}
