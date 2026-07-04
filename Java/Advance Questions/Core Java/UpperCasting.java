class Animal {
    void sound(){
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    void sound(){
        System.out.println("Dog barks");
    }
}

public class UpperCasting {
    public static void main(String[] args){
        Animal myDog = new Dog(); // Upcasting
        myDog.sound(); // Outputs: Dog barks
    }
}

// In this example, we have a base class Animal and a derived class Dog. When we create an instance of Dog and assign it to a reference of type Animal (upcasting), the overridden method sound() in Dog is called, demonstrating polymorphism in Java.
