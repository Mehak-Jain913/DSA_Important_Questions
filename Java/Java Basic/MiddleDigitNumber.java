import java.util.Scanner;

public class MiddleDigitNumber {
   public static void main(String[] args) {
      System.out.print("Enter a number: ");
      Scanner sc = new Scanner(System.in);
      int num = sc.nextInt();

      int temp = num; // keep a copy of number
      int count = 0;

      // count digits
      while (temp > 0) {
         temp = temp / 10;
         count++;
      }

      System.out.println("Total digits: " + count);

      int middle = count / 2; // 0-based index (from left)
      temp = num; // reset temp to original number

      // remove digits from right until reaching middle
      for (int i = 0; i < count - middle; i++) {
         int r = temp % 10;
         temp = temp / 10;

         if (i == count - middle - 1) {
            System.out.println("Middle Digit: " + r);
         }
      }

      sc.close();
   }
}
