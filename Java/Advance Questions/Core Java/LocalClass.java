class Outer {
    void display() {
        class Inner {
            void msg() {
                System.out.println("Hello from Local Class");
            }
        }
        Inner inner = new Inner();
        inner.msg();
    }
}
public class LocalClass {
    public  static void main(String[] args){
        Outer outer = new Outer();
        outer.display();
    }
}
