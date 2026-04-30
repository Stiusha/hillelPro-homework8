package app;

public class Main {

    private static final AmountService amountService = new AmountService();
    private static final BalanceService balanceService = new BalanceService();

    public static void main(String[] args) {
        Account account = new Account(1000.);
        System.out.printf("Balance is USD %.2f.%nEnter purchase amount, USD: ", account.getBalance());
        try {
            double amount = amountService.readAmount();
            balanceService.transaction(account, amount);
        } catch (FundsException e) {
            System.out.println(e.getMessage());
            return;
        }
        System.out.printf("Funds are OK. Purchase paid. %nBalance is USD %.2f", account.getBalance());
    }
}