package Day5;

public class PayPoly {
    public static void main(String[] args) {
        Payment payment;

        payment = new CardPayment();
        payment.pay(1500);

        payment = new UpiPayment();
        payment.pay(750);
    }
}

class Payment {
    void pay(double amount) {
        System.out.println("Generic payment: " + amount);
    }
}

class CardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by card: " + amount);
    }
}

class UpiPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid by UPI: " + amount);
    }
}

