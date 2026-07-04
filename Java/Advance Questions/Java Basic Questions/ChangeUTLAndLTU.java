import java.util.Scanner;

public class ChangeUTLAndLTU {
    public static void main(String[] args) {
        System.out.print("Enter a String: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            if ('a' <= curr && curr <= 'z') {
                char rep = (char) (curr - 32);
                System.out.println(curr + " replace by : " + rep);
            } else if ('A' <= curr && curr <= 'Z') {
                char rep = (char) (curr + 32);
                System.out.println(curr + " replace by : " + rep);
            } else {
                System.out.println(curr);
            }
        }
        sc.close();
    }
}
