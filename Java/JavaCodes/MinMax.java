import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        int arr[] = new int[5];
        Scanner item = new Scanner(System.in);
        System.out.print("Enter Elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = item.nextInt();
        }
        Calculate(arr);
        item.close();
    }

    public static void Calculate(int arr[]) {
        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]<min){
               min=arr[i];
            }
            if(arr[i]>max){
               max=arr[i];
            }
        }
        System.out.println("The Maximum Element is "+max);
        System.out.println("The Minimum Element is "+min);
    }
}
