package app;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AmountService {

    public double readAmount(){
        try {
            return new Scanner(System.in).nextDouble();
        }
        catch (InputMismatchException e){
            throw new FundsException("Invalid input amount");
        }
    }
}
