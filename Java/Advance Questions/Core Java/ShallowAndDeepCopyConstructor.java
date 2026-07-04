class Address {
    String street;
    String city;

    Address(String street, String city) {
        this.street = street;
        this.city = city;
    }

    // Copy constructor for deep copy
    Address(Address address) {
        this.street = address.street;
        this.city = address.city;
    }
}

class Person {
    String name;
    Address address;

    Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    // Shallow copy constructor
    Person(Person person) {
        this.name = person.name;
        this.address = person.address; // Shallow copy
    }

    // Deep copy constructor
    Person(Person person, boolean deepCopy) {
    this.name = person.name;
    if (deepCopy) {
        this.address = new Address(person.address); // Deep copy
    } else {
        this.address = person.address; // Shallow copy
    }
}
}

public class ShallowAndDeepCopyConstructor {
    public static void main(String[] args) {
        // Create an original object
        Person originalPerson = new Person("Alice", new Address("123 Main St", "Springfield"));

        // Perform a shallow copy
        Person shallowCopiedPerson = new Person(originalPerson);

        // Perform a deep copy
        Person deepCopiedPerson = new Person(originalPerson, true);

        // Modify the address of the original person
        originalPerson.address.street = "456 Elm St";

        // Display the addresses to see the effect of modifications
        System.out.println("Original Person Address: " + originalPerson.address.street);
        System.out.println("Shallow Copied Person Address: " + shallowCopiedPerson.address.street);
        System.out.println("Deep Copied Person Address: " + deepCopiedPerson.address.street);
    }
}