package app;

public class Main {

    public static void main(String[] args) {
        try {
            BalanceService balanceService = new BalanceService();
            balanceService.setBalance(1000.);
            System.out.printf("Balance is USD %.2f.%nEnter purchase amount, USD: ", balanceService.getBalance());
            double amount = new AmountService().readAmount();
            balanceService.transaction(amount);
            System.out.printf("Funds are OK. Purchase paid. %nBalance is USD %.2f", balanceService.getBalance());
        } catch (FundsException e) {
            System.out.println(e.getMessage());
        }
    }
}