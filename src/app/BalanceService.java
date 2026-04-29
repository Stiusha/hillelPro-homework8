package app;

public class BalanceService {

    public void transaction(Account account, double amount) {
        if (account.getBalance() < amount) {
            throw new FundsException("Insufficient funds!");
        }

        account.setBalance(account.getBalance() - amount);
    }
}
