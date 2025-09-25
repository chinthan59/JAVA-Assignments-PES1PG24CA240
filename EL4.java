abstract class OnlinePayment{
    abstract void pay();
}

class CreditCard extends OnlinePayment{
    void pay(){
        System.out.println("Paying with Credit Card");
    }
}

class UPIPayment extends OnlinePayment{
    void pay(){
        System.out.println("Paying with PayPal");
    }
}

public class EL4 {
    public static void main(String[] args) {
        OnlinePayment p1 = new CreditCard();
        p1.pay();

        OnlinePayment p2 = new UPIPayment();
        p2.pay();
    }
}
