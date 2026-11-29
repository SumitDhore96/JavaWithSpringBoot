abstract class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    abstract void makePayment();
}

class CreditCardPayment extends Payment {
    CreditCardPayment(double a) {
        super(a);
    }

    void makePayment() {
        System.out.println("Card payment: " + amount);
    }
}

class UPIPayment extends Payment {
    UPIPayment(double a) {
        super(a);
    }

    void makePayment() {
        System.out.println("UPI payment: " + amount);
    }
}

class CashPayment extends Payment {
    CashPayment(double a) {
        super(a);
    }

    void makePayment() {
        System.out.println("Cash payment: " + amount);
    }
}

public class PaymentDemo {
    public static void main(String[] args) {
        Payment[] payments = { new CreditCardPayment(5000), new UPIPayment(2000), new CashPayment(1000) };
        for (Payment p : payments)
            p.makePayment();
    }
}