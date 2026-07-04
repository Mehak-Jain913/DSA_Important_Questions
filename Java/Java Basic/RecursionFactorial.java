public class RecursionFactorial {
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } 
        int result = n* factorial(n-1);
        System.out.println("The factorial of "+ n + " is: "+result);
        return result;
    }

    public static void main(String[] args) {
        factorial(5);
    }
}
