//you are given something like this:{1, 2, {3,4}, {5,6}} 
//Your task: convert it into a single flat array →{1, 2, 3, 4, 5, 6}

import java.util.ArrayList;
import java.util.List;

public class SingleArray {
    public static void main(String[] args) {

        // Mixed Object array: contains Integers and int[] arrays
        Object arr[] = { 1, 2, new int[] { 3, 4 }, new int[] { 5, 6 } };

        // Dynamic list to store all flattened integer values
        List<Integer> result = new ArrayList<>();

        // Iterate over every element in the Object array
        for (Object element : arr) {

            // Case 1: If element is a single Integer
            if (element instanceof Integer) {
                // Cast Object to Integer and add to result list
                result.add((Integer) element);
            }

            // Case 2: If element is an int[] array
            else if (element instanceof int[]) {
                // Cast Object to int[] so we can use it as a normal array
                int[] temp = (int[]) element;

                // Add each value inside this int[] to the result list
                for (int e : temp) {
                    result.add(e);
                }
            }
        }

        // Convert List<Integer> to int[]
        int[] res = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            res[i] = result.get(i); // Auto-unboxing from Integer to int
        }

        // Print the final flattened array in [1,2,3,4,5,6] format
        System.out.print("[");
        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i]);

            // Print comma after each element except the last one
            if (i < res.length - 1) {
                System.out.print(",");
            }
        }
        System.out.println("]"); // Close the array bracket
    }
}

/*
 * Autoboxing is a feature in Java where the compiler automatically converts a
 * primitive data type (like int, char, double) into its wrapper class object
 * (Integer, Character, Double, etc.)
 * Autoboxing = automatic conversion from primitive → object
 * Because some Java data structures (like ArrayList) cannot store primitive
 * types.
 * They can store objects only.
 */

// enhanced for loop (for-each loop)
// instanceof checks the runtime type of element.

/*
 * But Java does NOT know at compile time what type element will be
 * Java cannot convert an Object to Integer automatically →
 * because Object is a parent class, not a primitive.
 */