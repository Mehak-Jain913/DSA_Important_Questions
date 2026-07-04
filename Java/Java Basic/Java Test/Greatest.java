import java.util.Scanner;

public class Greatest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();
        int max=a;
        
        if(max<b){
            max=b;
        }
        if(max<c){
            max=c;
        }
        if(max<d){
            max=d;
        }
        System.out.println("The Maximum Number Among four Numbers is "+ max);
        sc.close();
    }
}