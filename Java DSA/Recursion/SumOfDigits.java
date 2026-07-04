public class SumOfDigits {

    // Recursive function to calculate sum of digits
    public static int sum(int n) {
        if (n == 0) {
            return 0; // Base case
        }
        return (n % 10) + sum(n / 10); // Recursive step
    }

    public static void main(String[] args) {
        int n = 12345;
        int result = sum(n);
        System.out.println("Sum of digits: " + result);
    }
}

// A function is tail recursive only if the recursive call is the last operation
// in the function.
// Here, after calling sum(n / 10), Java still has to add n % 10 to the returned
// value.So some work is pending after the recursive call → not tail recursion.
