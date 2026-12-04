package Day4;

class BankAccount{
    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance){
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    void deposit(double amount){
        if(amount>0){
            balance += amount;
        }
    }

    void displayBalance(){
        System.out.println(accountHolder + ":" + balance);
    }
}


public class Bank {
    public static void main(String arg[]){
        BankAccount account = new BankAccount("Mayur", 1000000);
        account.deposit(50000);
        account.displayBalance();
    }
}