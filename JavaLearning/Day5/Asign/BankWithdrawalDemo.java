package Day5.Asign;

public class BankWithdrawalDemo {
    public static void main(String arg[]){
        BankAccount9 acc = new BankAccount9(1000);
        try {
            acc.withdraw(1500);
        } catch (InsufficientFundsException e) {
            System.out.println("Transaction Failed: " + e.getMessage());
        }
    }
}

class InsufficientFundsException extends Exception{
    InsufficientFundsException(String msg){
        super(msg);
    }
}

class BankAccount9{
    double balance;

    BankAccount9(double balance){
        this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientFundsException{
        if(amount > balance){
            throw new InsufficientFundsException("Withdrawal of " + amount + " exceeds balance of " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawn: " + amount + " | Remaining balance: " + balance);
    }
}