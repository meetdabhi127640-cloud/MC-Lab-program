class BankAccount {

    private double balance;

    // Constructor
    BankAccount(double balance) {
        this.balance = balance;
    }

    // Deposit money
    void deposit(double amount) {

        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid Deposit Amount.");
        }
    }

    // Withdraw money
    void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Invalid Transaction.");
        }
    }

    // Display balance
    void displayBalance() {
        System.out.println("Current Balance: " + balance);
    }
}

public class BankAccountDemo {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(5000);

        account.displayBalance();

        account.deposit(2000);

        account.displayBalance();

        account.withdraw(1500);

        account.displayBalance();

        account.withdraw(10000);
    }
}