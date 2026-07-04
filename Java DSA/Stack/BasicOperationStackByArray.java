public class BasicOperationStackByArray {
    int maxSize;
    int top=-1;
    int[] stackArray;
    public BasicOperationStackByArray(int size){
        this.maxSize=size;
        stackArray=new int[maxSize];
    }

    public void push(int value){
        if(top==maxSize-1){
            System.out.println("Stack is full");
        }else{
            top++;
            stackArray[top]=value;
        }
    }

    public int pop(){
        if(top==-1){
            System.out.println("stack is empty");
            return -1;
        }else{
            int value=stackArray[top];
            top--;
            return value;
        }
    }

    public int peek(){
        if(top==-1){
            System.out.println("stack is empty");
            return -1;
        }else{
            return stackArray[top];
        }
    }

    public boolean isEmpty(){
        return top==-1;
    }

    public boolean isFull(){
        return top==maxSize-1;
    }

    public int size(){
        return top+1;
    }

    public void printStackElements(){
        if(top==-1){
            System.out.println("stack is empty");
        }else{
            for(int i=top;i>=0;i--){
                System.out.println(stackArray[i]);
            }
        }
    }

    public static void main(String[] args){
    BasicOperationStackByArray stack=new BasicOperationStackByArray(5);
    stack.push(10);
    stack.push(20);
    stack.push(30);
    stack.push(40);
    stack.push(50);
    stack.printStackElements();
    System.out.println("Top element is: " + stack.peek());
    System.out.println("Stack size is: " + stack.size());
    System.out.println("Popped element is: " + stack.pop());
    System.out.println("The Elements after pop is : " );
    stack.printStackElements();
    System.out.println("Stack size after pop is: " + stack.size());
    }
}

//stack operations are : push, pop , peek, isEmpty, isFull, size
