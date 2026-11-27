class BankAccount{
    String accountHolder;
    double balance;

    BankAccount(String accountHolder, double balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
    }

    void deposite(double amount){
        if(amount > 0){
            balance += amount;
        }
    }

    void displayBalance(){
        System.out.println(accountHolder + ":" + balance);
    }
}
class BankDemo {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("Rohan", 1000);
        account.deposite(500);
        account.displayBalance();
    }        
}