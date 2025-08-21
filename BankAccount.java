public class BankAccount {

    private long balance = 0 ;

    public synchronized void deposit(double amount){
        balance += amount;
    }

    public synchronized void withdraw(double amount){
        if(balance >= amount){
            balance -= amount;
        }
    }

    public synchronized double getBalance(){
        return this.balance;
    }
}