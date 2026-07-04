// Question 8. WAP to find middle digit of a given number.
public class MiddleDigit {

    public static void findMiddleDigit(int num) {
        String numStr = Integer.toString(Math.abs(num)); // Convert to string, ignore sign
        int len = numStr.length();
        int mid = len / 2;

        if (len % 2 == 1) {
            // Odd number of digits: single middle digit
            System.out.println("Middle digit: " + numStr.charAt(mid));
        } else {
            // Even number of digits: choose to print left middle digit
            System.out.println("Middle digit (left one): " + numStr.charAt(mid - 1));
        }
    }

    /*
Explanation
Convert number to string using Integer.toString().

Find length and middle index.

If length is odd, directly pick the middle digit.

If length is even, we print the left middle digit (you can modify to print both if you like).

     */

    public static void main(String[] args) {
        int number1 = 12345;
        int number2 = 987654;

        System.out.println("Number: " + number1);
        findMiddleDigit(number1);

        System.out.println("\nNumber: " + number2);
        findMiddleDigit(number2);
    }
}

