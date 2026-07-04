
enum Day {
    SUNDAY,
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY
}
public class InbuiltEnumFunctions {
    public static void main(String[] args) {
        // Using the built-in enum methods
        Day today = Day.WEDNESDAY;
        // today is an instance of the enum Day

        // name() method
        System.out.println("Enum Constant Name: " + today.name());

        // ordinal() method
        System.out.println("Enum Ordinal: " + today.ordinal());

        // values() method
        System.out.println("All Days:");
        for (Day day : Day.values()) {
            System.out.println(day);
        }

        // valueOf() method
        Day specificDay = Day.valueOf("FRIDAY");
        System.out.println("Specific Day: " + specificDay);
    }
}

// name() method returns the name of the enum constant as a string.
// ordinal() method returns the position of the enum constant in its enum declaration, starting from 0.
// values() method returns an array containing all the constants of the enum in the order they are
// valueOf() method returns the enum constant of the specified enum type with the specified name.