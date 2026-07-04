import java.util.*;

// Abstract Base Class
abstract class Account {
    private String accountNumber;
    private String holderName;
    protected double balance; // protected so child classes can access

    public Account(String accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
    }

    // Encapsulation: getters
    public String getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }

    // Abstract methods (to be implemented differently by subclasses)
    public abstract void withdraw(double amount);

    // Common method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

// Savings Account Class
class SavingsAccount extends Account {
    private double interestRate = 0.03; // 3%

    public SavingsAccount(String accountNumber, String holderName, double initialDeposit) {
        super(accountNumber, holderName, initialDeposit);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Savings Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient funds in Savings!");
        }
    }

    public void addInterest() {
        double interest = balance * interestRate;
        balance += interest;
        System.out.println("Interest Added: " + interest);
    }
}

// Current Account Class
class CurrentAccount extends Account {
    private double overdraftLimit = 5000;

    public CurrentAccount(String accountNumber, String holderName, double initialDeposit) {
        super(accountNumber, holderName, initialDeposit);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Current Withdrawn: " + amount);
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }
}

// Transaction Class
class Transaction {
    private String type;
    private double amount;
    private Date date;

    public Transaction(String type, double amount) {
        this.type = type;
        this.amount = amount;
        this.date = new Date();
    }

    @Override
    public String toString() {
        return date + " | " + type + " | Amount: " + amount;
    }
}

// Bank Class
class Bank {
    private Map<String, Account> accounts = new HashMap<>();
    private Map<String, List<Transaction>> transactions = new HashMap<>();

    public void createAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
        transactions.put(account.getAccountNumber(), new ArrayList<>());
        System.out.println("Account Created Successfully!");
    }

    public void deposit(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            acc.deposit(amount);
            transactions.get(accountNumber).add(new Transaction("Deposit", amount));
        } else {
            System.out.println("Account not found!");
        }
    }

    public void withdraw(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc != null) {
            acc.withdraw(amount);
            transactions.get(accountNumber).add(new Transaction("Withdraw", amount));
        } else {
            System.out.println("Account not found!");
        }
    }

    public void transfer(String fromAcc, String toAcc, double amount) {
        Account acc1 = accounts.get(fromAcc);
        Account acc2 = accounts.get(toAcc);
        if (acc1 != null && acc2 != null) {
            acc1.withdraw(amount);
            acc2.deposit(amount);
            transactions.get(fromAcc).add(new Transaction("Transfer Out", amount));
            transactions.get(toAcc).add(new Transaction("Transfer In", amount));
            System.out.println("Transfer Successful!");
        } else {
            System.out.println("Account(s) not found!");
        }
    }

    public void showTransactions(String accountNumber) {
        List<Transaction> txList = transactions.get(accountNumber);
        if (txList != null) {
            System.out.println("Transaction History for " + accountNumber + ":");
            for (Transaction tx : txList) {
                System.out.println(tx);
            }
        } else {
            System.out.println("No transactions found!");
        }
    }
}

// Main Driver
public class Banking {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts
        Account acc1 = new SavingsAccount("1001", "Alice", 5000);
        Account acc2 = new CurrentAccount("1002", "Bob", 2000);

        bank.createAccount(acc1);
        bank.createAccount(acc2);

        // Perform operations
        bank.deposit("1001", 1000);
        bank.withdraw("1001", 2000);
        bank.deposit("1002", 1500);
        bank.transfer("1001", "1002", 500);

        // Add interest to savings
        ((SavingsAccount) acc1).addInterest();

        // Show transactions
        bank.showTransactions("1001");
        bank.showTransactions("1002");

        // Show details
        acc1.displayDetails();
        acc2.displayDetails();
    }
}
