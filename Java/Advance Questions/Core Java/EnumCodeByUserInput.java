//enum is a special data type that enables for a variable to be a set of predefined constants.
//enum in Java is more powerful than in other programming languages because it is a full-fledged class that can have fields, methods, and constructors.
//Each constant in the enum is an instance of the enum type.
//Here is an example of an enum in Java that represents directions with associated angles and messages.
//North, South, East, and West are the constants of the enum Directions and they are also called enum constant.
//enum constants are implicitly public, static, and final.
//enum type -> it is a special data type that enables for a variable to be a set of predefined constants.

import java.util.Scanner;

enum Directions {
    North(0, "Upward Direction"), South(180, "Downward Direction"), East(90, "Right Direction"),
    West(270, "Left Direction");

    private final int angle;
    private final String message;

    Directions(int angle, String message) {
        this.angle = angle;
        this.message = message;
    }

    public int getAngle() {
        return angle;
    }

    public String getMessage() {
        return message;
    }
}

public class EnumCodeByUserInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a direction (North, South, East, West): ");
        String userInput = scanner.nextLine();
       try {
              Directions direction = Directions.valueOf(userInput);
              System.out.println("Angle: " + direction.getAngle() + ", Message: " + direction.getMessage());   
       } catch (IllegalArgumentException e) {
              System.out.println("Invalid direction entered. Please enter one of: North, South, East, West.");
              e.printStackTrace(); // (Optional) prints technical details
       }
         scanner.close();
    }
}

// valueOf() method is used to convert a string input to the corresponding enum constant.
