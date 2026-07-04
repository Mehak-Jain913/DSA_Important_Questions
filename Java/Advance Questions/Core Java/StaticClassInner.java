class OuterClass {
    static class StaticInnerClass {
        void display() {
            System.out.println("Inside Static Inner Class");
        }
    }
}

public class StaticClassInner {
    public static void main(String[] args){
        OuterClass.StaticInnerClass inner = new OuterClass.StaticInnerClass();
        inner.display();
    }
}
