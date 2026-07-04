class Animal {
    void eat() {
        System.out.println("Eating...");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Barking...");
    }
}

public class LowerCasting {
    public static void main(String[] args){
        Animal myAnimal = new Dog(); // Upcasting
        myAnimal.eat(); // Outputs: Eating...

        // Downcasting
        if (myAnimal instanceof Dog) {
            Dog myDog = (Dog) myAnimal; // Downcasting
            myDog.bark(); // Outputs: Barking...
        } else {
            System.out.println("The object is not of type Dog");
        }   
    }
}

// In this example, we first upcast a Dog object to an Animal reference. Then, we check if the Animal reference is actually pointing to a Dog object using instanceof before downcasting it back to Dog. This ensures type safety and prevents ClassCastException at runtime.

// Note: Always perform instanceof check before downcasting to avoid runtime exceptions.
