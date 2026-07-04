public class Validate {

    static int top = -1;
    static final int MAX_SIZE = 10;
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
    public static int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        } else {
            return stack[top];
        }
    }

    public static void main(String[] args) {
        // This work perfect when opening brackets are more than closing brackets.
        /*When closing brackets are more than the opening brackets , The stack is empty
        before*/
        String expression = "())";
        int n=0;
        int m=0;
        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);// cannot convert char to string
            if (ch == '(' || ch == '[' || ch == '{') {
                n++;
                push(ch);
            }
            if (ch == ')' || ch == ']' || ch == '}') {
                m++;
                char item = pop();
                if (ch == '(' && item == ')' || ch == '[' && item == ']' || ch == '{' && item == '}') {
                    continue;
                }
            }
        }
        if(m>n){
        System.out.println("Expression is not a Valid Expression");
        }
        else if (top == -1) {
            System.out.println("Stack is empty");
            System.out.println("Expression is a Valid Expression");
        } else {
            System.out.println("Stack is not empty");
            System.out.println("Expression is not a Valid Expression");
        }
    }
}
