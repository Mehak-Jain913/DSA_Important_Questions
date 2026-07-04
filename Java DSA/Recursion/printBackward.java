public class printBackward {

    public static void print(int n) {
        if (n == 11) {
            return;
        }
        int result = n;
        print(n + 1);
        System.out.println(result);
    }

    public static void main(String[] args) {
        print(1);
    }
}
