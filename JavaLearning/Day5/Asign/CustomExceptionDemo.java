package Day5.Asign;

public class CustomExceptionDemo {
    public static void main(String arg[]){
        BankAccount acc = new BankAccount(500);
        try {
            acc.withdraw(800);
        } catch (InsufficientBalanceException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}

class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String msg){
        super(msg);
    }
}

class BankAccount{
    double balance;

    BankAccount(double balance){
        this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientBalanceException{
        if(amount > balance){
            throw new InsufficientBalanceException("Insufficient balance: available = " + balance);
        }
        balance -= amount;
    }
}