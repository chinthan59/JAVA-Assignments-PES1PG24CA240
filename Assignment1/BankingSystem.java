// Superclass
class BankAccount {
    protected String accountNumber;
    protected double balance;

    // Constructor
    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Method Overloading: deposit
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + " | New Balance: " + balance);
    }

    // Overloaded method (deposit with description)
    public void deposit(double amount, String description) {
        balance += amount;
        System.out.println("Deposited: " + amount + " (" + description + ") | New Balance: " + balance);
    }

    // Withdraw method (to be overridden)
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void displayBalance() {
        System.out.println("Account: " + accountNumber + " | Balance: " + balance);
    }
}

// Subclass
class SavingsAccount extends BankAccount {
    private double minimumBalance;

    // Constructor
    public SavingsAccount(String accountNumber, double balance, double minimumBalance) {
        super(accountNumber, balance);
        this.minimumBalance = minimumBalance;
    }

    // Method Overriding: withdraw
    @Override
    public void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + " | Remaining Balance: " + balance);
        } else {
            System.out.println("Withdrawal denied! Balance cannot go below minimum balance of " + minimumBalance);
        }
    }
}

// Main Class
public class BankingSystem {
    public static void main(String[] args) {
        // Create Savings Account
        SavingsAccount sa = new SavingsAccount("SA123", 5000, 1000);

        sa.displayBalance();

        // Method Overloading (deposit)
        sa.deposit(2000);
        sa.deposit(1500, "Salary Credit");

        // Method Overriding (withdraw)
        sa.withdraw(3000); 
        sa.withdraw(4000); 
    }
}
