class Shape {
   String color;

   Shape(String color) {
      this.color = color;
   }

   public void display_Color() {
      System.out.println("Color: " + color);
   }
}

class Rectangle extends Shape {
   int length;
   int breadth;

   Rectangle(int length, int breadth) {
      super("red");
      this.display_Color();
      this.length = length;
      this.breadth = breadth;
   }

   public void getData() {
      System.out.println("The area of Rectangle : " + length * breadth);
   }
}

public class ShapeMain {
   public static void main(String[] args) {
      Rectangle rec = new Rectangle(4, 5);
      rec.getData();
   }
}
