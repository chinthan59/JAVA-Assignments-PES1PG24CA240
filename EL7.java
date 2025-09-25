class BankAccount{
    void deposit(int amount){
        int balance=0;
        System.out.println("Deposited: " + amount);
        balance+=amount;
        System.out.println("New Balance: " + balance);
    }

    void deposit(int amount, String AccNumber){
        int balance=0;
        System.out.println("Deposited: " + amount + " to account number: " + AccNumber);
        balance+=amount;
        System.out.println("New Balance: " + balance);
    }
}
public class EL7 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposit(500);
        account.deposit(1000, "CNB123456789");
    }
}
