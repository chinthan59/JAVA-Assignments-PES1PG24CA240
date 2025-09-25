abstract class BankAccount{
    abstract void calculateInterest();
    int amount=10000;
}

class SavingsAccount extends BankAccount{
    float intrest=0.7f;
    float sintr=amount * intrest;
    void calculateInterest(){
        System.out.println("Calculating interest for Savings Account: "+sintr);
    }
}

class CurrentAccount extends BankAccount{
    float intrest=0.5f;
    float cintr=amount * intrest;
    void calculateInterest(){
        System.out.println("Calculating interest for Current Account: "+cintr);
    }
}

public class EL1 {
    public static void main(String[] args) {
        BankAccount ac1=new SavingsAccount();
        ac1.calculateInterest();

        BankAccount ac2=new CurrentAccount();
        ac2.calculateInterest();
    }
}
