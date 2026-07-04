import java.util.Scanner;

public class FindASCIIForCharacter {
    public static void main(String[] args) {
        System.out.print("Enter a String: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            int value = (int) curr;
            System.out.println(curr + " ASCII Value is : " + value);
        }
        sc.close();
    }
}
