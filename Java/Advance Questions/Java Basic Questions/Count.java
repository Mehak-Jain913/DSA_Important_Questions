import java.util.Scanner;

public class Count {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String str = sc.nextLine();
        int small = 0;
        int big = 0;
        int special = 0;
        int num = 0;
        for (int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            if ('a' <= curr && curr <= 'z') {
                small++;
            } else if ('A' <= curr && curr <= 'Z') {
                big++;
            } else if ('0' <= curr && curr <= '9') {
                num++;
            } else {
                special++;
            }
        }
        System.out.println("small : " + small + " , big : " + big + " digit : " + num + " special : " + special);
        sc.close();
    }
}