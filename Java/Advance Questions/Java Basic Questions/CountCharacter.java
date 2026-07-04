import java.util.Scanner;

public class CountCharacter {
    public static void main(String[] args) {
        System.out.print("Enter a String: ");
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        char[] strArray = str.toCharArray();
        for (int i = 0; i < strArray.length; i++) {
            System.out.print(strArray[i] + ",");
        }

        System.out.println();

        for (int i = 0; i < strArray.length - 1; i++) {
            for (int j = 0; j < strArray.length - i - 1; j++) {
                if (strArray[j] > strArray[j + 1]) {
                    char temp = strArray[j];
                    strArray[j] = strArray[j + 1];
                    strArray[j + 1] = temp;
                }
            }
        }

        for (int i = 0; i < strArray.length; i++) {
            System.out.print(strArray[i] + ",");
        }

        System.out.println();

        char curr = strArray[0];
        int count = 0;
        for (int i = 0; i < strArray.length; i++) {
            if (curr == strArray[i]) {
                count++;
            } else {
                System.out.println("The frequency of " + curr + " is : " + count);
                curr = strArray[i];
                count = 1;
            }
        }
        System.out.println("The frequency of " + curr + " is : " + count);

        sc.close();
    }
}

/*
 * In Bubble Sort->Number of Passes->n-1 And Each Pass comparisons are n-i-1
 * ->TC=O(n^2) All three cases ->Best Case:With optimization: O(n) ,Without
 * optimization: O(n²)
 */

// Arrays.toString(Array_Name);->Convert Array to String
