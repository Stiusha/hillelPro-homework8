package app;

public class BalanceService {

    private double balance = 0;

    public double getBalance() {
        return this.balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void transaction(double amount) {
        if (this.balance < amount) {
            throw new FundsException("Insufficient funds!");
        }
        this.balance = this.balance - amount;
    }

}
