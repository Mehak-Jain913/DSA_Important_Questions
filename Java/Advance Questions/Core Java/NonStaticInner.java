class OuterClass {
    private String outerField = "Outer Field";

    class InnerClass {
        public void display() {
            System.out.println("Accessing: " + outerField);
        }
    } 
}

public class NonStaticInner {
    public static void main(String[] args){
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();
        inner.display();
    }
}
