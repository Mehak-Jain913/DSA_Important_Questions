import java.util.Scanner;

public class MaximumMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the marks: ");
        int first = sc.nextInt();
        int second = sc.nextInt();
        int third = sc.nextInt();
        int fourth = sc.nextInt();
        int fifth = sc.nextInt();
        int max=first;
        if(second>max){
            max=second;
        }
        if(third>max){
            max=third;
        }
        if(fourth>max){
            max=fourth;
        }
        if(fifth>max){
            max=fifth;
        }
        System.out.println("The Maximum Marks is : "+max);
        sc.close();
    }
}
