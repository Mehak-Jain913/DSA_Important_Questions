import java.util.Arrays;

public class ArraytoString {
    public static void main(String[] args){
        int[] numbers = {5,3,8,1,2};
        String arrayString = Arrays.toString(numbers);
        System.out.println("Array as String: " + arrayString);

        String[] stringArray = {"apple", "banana", "cherry"};
        String str = String.join(", ", stringArray);
        System.out.println("String Array as String: " + str);

        int n=12345;
        String numStr = Integer.toString(n);
        System.out.println("Integer as String: " + numStr.length());

        String names="Mehak jain Munmun jain";
        String[] name=names.split("\\s+");
        System.out.println("String to Array: " + Arrays.toString(name));
    }
}

//Integer.toString(n) can also be used to convert an integer to a string.
//Alternatively, String.valueOf(n) can also be used for the same purpose.
//split() method of the String class can be used to convert a string into an array based on a specified delimiter.
