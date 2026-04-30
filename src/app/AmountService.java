package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AmountService {

    public double readAmount() {
        try {
            double amount = new Scanner(System.in).nextDouble();
            if (amount < 0) {
                throw new FundsException("Amount is negative");
            }
            return amount;
        } catch (InputMismatchException e) {
            throw new FundsException("Invalid input amount");
        }
    }
}
