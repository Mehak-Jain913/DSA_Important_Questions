import java.util.Scanner;

public class TowerOfHanoi {

    public static void towerOfHanoi(int n , char source , char helper , char destination){
        if(n==1){
            System.out.println("disk "+n+ " move from "+source+" to "+destination);
            return;
        }
            towerOfHanoi(n-1 , source , destination , helper);
            System.out.println("disk "+n+ " move from "+source+" to "+destination);
            towerOfHanoi(n-1 , helper , source , destination);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the Number of Disks:");
        int n=sc.nextInt();
        towerOfHanoi(n, 'A', 'B', 'C');
        sc.close();
    }
}

// Time Complexity: O(2^n)->t(n)=2*t(n-1)+O(1)
// Space Complexity: O(n) (due to recursion stack)
