import java.util.*;

public class Demo {
    public static void display(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void read(int arr[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        sc.close();
    }

    public static void main(String args[]) {
        int arr[] = new int[5]; // Create
        read(arr);
        display(arr);
        arr[0] = 100;// array is mutuable
        display(arr);
    }
}