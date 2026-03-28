class Account {
    String accountHolderName;
    int accountNumber;
    double balance;

    // Default Constructor
    Account() {
        accountHolderName = "Unknown";
        accountNumber = 0;
        balance = 0.0;
    }

    // Parameterized Constructor (2 args)
    Account(String name, int accNo) {
        accountHolderName = name;
        accountNumber = accNo;
        balance = 0.0;
    }

    // Parameterized Constructor (3 args)
    Account(String name, int accNo, double bal) {
        accountHolderName = name;
        accountNumber = accNo;
        balance = bal;
    }

    // Method Overloading: deposit
    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    void deposit(double amount, double bonus) {
        balance += (amount + bonus);
        System.out.println("Deposited: " + amount + " + Bonus: " + bonus);
    }

    // Display method
    void display() {
        System.out.println("Name: " + accountHolderName +
                           ", Acc No: " + accountNumber +
                           ", Balance: " + balance);
    }
}

public class Main {
    public static void main(String[] args) {

        // Using different constructors
        Account a1 = new Account();
        Account a2 = new Account("Sachin", 101);
        Account a3 = new Account("Rahul", 102, 5000);

        // Operations
        a1.deposit(1000);
        a1.display();

        a2.deposit(2000, 200);
        a2.display();

        a3.deposit(1500);
        a3.display();
    }
}
