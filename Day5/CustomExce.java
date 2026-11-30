class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount { 
    private double balance = 5000;

    public void withdraw(double amount) throws InsufficientBalanceException{
        if (amount <= 0){
            throw new IllegalArgumentException("Amount must be greater than zero");
        }
        if (amount > balance){
            throw new InsufficientBalanceException("Insufficient Balance Available : " + balance);
        }
        balance -= amount;
        System.out.println("Withdrawal successful. New balance: " + balance);
    }
    
}
class CustomExce {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        try {
            account.withdraw(6000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}