import java.util.Scanner;

public class bankAccount {
    int accountNumber;
    String name;
    double balance;
    Double total=0.1;

    public void deposit(double amount) {
        if (amount > 0) {
            total = total + amount;
        }
    }

    public void withDraw(double withDrawAmount) {
        if (withDrawAmount > 0) {
            total = total - withDrawAmount;
        }
    }

    public void display() {
        System.out.println("The  total money of person in the bank is: "+total);
    }

    public static void main(String[] args) {
        bankAccount obj = new bankAccount();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter amount to deposit:");
        Double amount = sc.nextDouble();
        obj.deposit(amount);

        System.out.print("Enter amount to withDraw:");
        Double withDrawAmount = sc.nextDouble();
        obj.withDraw(withDrawAmount);

        obj.display();
    }
}
