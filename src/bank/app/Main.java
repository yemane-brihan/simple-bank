package bank.app;

import java.math.BigDecimal;
import java.util.ArrayList;

import bank.model.Account;
import bank.model.CheckingAccount;
import bank.model.SavingsAccount;;

public class Main {
    public static void main(String[] args) {

        ArrayList<Account> accounts = new ArrayList<>();

         Account account1 = new SavingsAccount("yemane", new BigDecimal("100"), 1, new BigDecimal("0.12"));
            System.out.println(account1.getBalance());

        try {

           
            account1.withdraw(null);
            account1.withdraw(new BigDecimal("150"));
            account1.deposit(new BigDecimal("50"));

        } catch (IllegalArgumentException ex) {
            System.out.println("Refused: " + ex.getMessage());

        } catch (IllegalStateException ex) {
            System.out.println("Refused:" + ex.getMessage());
        }
        System.out.println("======================================");
        try {
        
            Account c1 = new CheckingAccount("yemane", new BigDecimal("1000"), 2,
                    new BigDecimal("500"), new BigDecimal("5"));

            c1.withdraw(new BigDecimal("400"));
            System.out.println(c1.getBalance());
            System.out.println(c1.getAvailableFunds());
        } catch (IllegalArgumentException ex) {
            System.out.println("Refused:" + ex.getMessage());

        }

    }
}