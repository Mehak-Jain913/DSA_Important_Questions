public class ExceptionHandling {
    public static void main(String[] args) {
        // try {
        // int result = 10 / 0; // This will cause ArithmeticException
        // } catch (ArithmeticException e) {
        // System.out.println("Caught an ArithmeticException: " + e.getMessage());
        // } finally {
        // System.out.println("Execution of the try-catch block is complete.");
        // }

        // try {
        // String str = null;
        // System.out.println(str.length()); // This will cause NullPointerException
        // } catch (NullPointerException e) {
        // System.out.println("Caught a NullPointerException: " + e.getMessage());
        // }

        try {
            int[] arr = new int[5];
            System.out.println(arr[10]); // This will cause ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught an ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        try {
            String str = "abc";
            int num = Integer.parseInt(str); // This will cause NumberFormatException
            System.out.println(num);
        } catch (NumberFormatException e) {
            System.out.println("Caught a NumberFormatException: " + e.getMessage());
        }

        try {
            throw new Exception("This is a custom exception");
        } catch (Exception e) {
            System.out.println("Caught a general Exception: " + e.getMessage());
        }
    }
}
