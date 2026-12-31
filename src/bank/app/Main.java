package bank.app;

import java.math.BigDecimal;

import bank.model.Account;
import bank.model.CheckingAccount;
import bank.model.Customer;
import bank.model.SavingsAccount;
import bank.service.Bank;

public class Main {
    public static void main(String[] args) {

        Account account1 = new SavingsAccount("yemane", new BigDecimal("100"), 3, new BigDecimal("0.12"));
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

        Account x = new SavingsAccount("X", new BigDecimal("0"), 1, new BigDecimal("0.12"));

        System.out.println(x.getTransactions().size());
        x.deposit(new BigDecimal("1000"));
        x.withdraw(new BigDecimal("200"));
        System.out.println(x.getTransactions().size());
        System.out.println("====================");
        System.out.println(x.getTransactions());
        System.out.println("+==================");
        System.out.println(x.getBalance());
        x.applyMonthEnd();
        System.out.println("+++++++++++++++++++++");
        System.out.println(x.getBalance());
        System.out.println(x.getTransactions());

        Account c = new CheckingAccount("y", new BigDecimal("100"), 2, new BigDecimal("200"), new BigDecimal("10"));
        c.applyMonthEnd();
        System.out.println(c.getBalance());

        System.out.println(c.getStatement());

        Customer customer = new Customer("abeb", 2);
        try {
            customer.addAccount(account1);
            customer.addAccount(x);

        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        System.out.println(customer.getAccounts().size());
        try {
            customer.addAccount(x);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        System.out.println(customer.getAccounts().size());

        try {
            customer.addAccount(null);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        try {
            customer.searchAccount(1);
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
        }
        System.out.println("++++++++++++");

        System.out.println(customer.searchAccount(0));
         Bank bank = new Bank();
         Bank bank2 = new Bank();
         System.out.println(bank.generateAccountNumber());
         System.out.println(bank.generateAccountNumber());
        System.out.println(bank2.generateAccountNumber());
        System.out.println(bank2.generateAccountNumber());
    }

   
}