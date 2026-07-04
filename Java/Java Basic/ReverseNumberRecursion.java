public class ReverseNumberRecursion {
    public static void reverseNumber(int number){
        if(number>100){
            return;
        }
        reverseNumber(number+1);
        System.out.println(number);

    }
    public static void main(String[] args){
        reverseNumber(0);
    }
}
