import java.util.Scanner;

public class SumAverage {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner item = new Scanner(System.in);
        System.out.print("Enter Elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = item.nextInt();
        }
        calculate(arr);
        item.close();
    }

    public static void calculate(int arr[]) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum +=arr[i];
        }
        int average = sum / arr.length;
        System.out.println("The Total Sum is: " + sum);
        System.out.println("The Average is : " + average);
    }
}
