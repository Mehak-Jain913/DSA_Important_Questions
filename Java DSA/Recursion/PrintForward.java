public class PrintForward {

    public static int print(int n){
        if(n==11){
            return 11;
        }
        System.out.println(n);
        return print(n+1); // tail recursion
    }
    public static void main(String[] args){
        print(1);
    }
}
