import java.util.Scanner;

public class FindCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = sc.nextLine();
        System.out.print("Enter Character : ");
        char character = sc.next().charAt(0);
        boolean found = false;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == character) {
                System.out.println("The Character found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The Character is not found!");
        }
        sc.close();
    }
}
