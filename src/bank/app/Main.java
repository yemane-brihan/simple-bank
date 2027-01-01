package bank.app;

import java.math.BigDecimal;
import bank.model.Account;
import bank.model.CheckingAccount;
import bank.model.Customer;
import bank.model.SavingsAccount;
import bank.service.Bank;

public class Main {
    public static void main(String[] args) {

        Account account1 = new SavingsAccount("yemane", 9, new BigDecimal("100"), new BigDecimal("0.12"));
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

            Account c1 = new CheckingAccount("yemane", 7, new BigDecimal("1000"),
                    new BigDecimal("500"), new BigDecimal("5"));

            c1.withdraw(new BigDecimal("400"));
            System.out.println(c1.getBalance());
            System.out.println(c1.getAvailableFunds());
        } catch (IllegalArgumentException ex) {
            System.out.println("Refused:" + ex.getMessage());

        }

        Account x = new SavingsAccount("X", 4, new BigDecimal("0"), new BigDecimal("0.12"));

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

        Account c = new CheckingAccount("y", 2, new BigDecimal("100"), new BigDecimal("200"), new BigDecimal("10"));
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
        Customer c1 = new Customer("yemane", 3);
        c1.addAccount(account1);
        bank.addCustomer(c1);

        System.out.println(bank.openchecking(3, new BigDecimal("100"), new BigDecimal("70"), new BigDecimal("0.12"))

        );
        System.out.println(bank.findAccount(1001));
        
        Customer customer3 = new Customer("Abebe", 10);
        bank.addCustomer(customer3);
        bank.openchecking(10, new BigDecimal("200"), new BigDecimal("500"), new BigDecimal("10"));
        Customer customer2= new Customer("yeshewas", 20);
        bank.addCustomer(customer2);
        bank.opengSaving(20, new BigDecimal("200"),new BigDecimal("0.12"));
        bank.Transfer(1002, 1003, new BigDecimal("100"));
      System.out.println(bank.findAccount(1002).getAvailableFunds());
      System.out.println(bank.findAccount(1003).getBalance()); 
      System.out.println(bank.findAccount(1002).getTransactions());
      System.out.println(bank.findAccount(1003).getTransactions());
    }

}