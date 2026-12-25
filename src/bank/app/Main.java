package bank.app;

import java.math.BigDecimal;

import bank.model.Account;

public class Main {
    public static void main(String[] args) {
        BigDecimal bg = new BigDecimal("0");

        try {
            Account account1 = new Account("yemane", bg, 1661853653);
             Account account2 = new Account("", bg, 1661853653);
             Account account3 = new Account(" ", bg, 1661853653);
            account1.deposit(new BigDecimal(100));
            System.out.println(account1.getBalance());
            account1.deposit(new BigDecimal(-5));
            account1.deposit(null);
            account1.deposit(new BigDecimal(30));
            System.out.println(account1.getBalance());
            account1.withdraw(new BigDecimal(500));
            System.out.println(account1.getBalance());
            account1.withdraw(new BigDecimal(0));
            System.out.println(account1.getBalance());
             account2.deposit(new BigDecimal(100));
             account3.deposit(new BigDecimal(45));

        } catch(NumberFormatException ex){
            System.out.println("Invalid number:" +ex.getMessage());
        }
        catch(IllegalStateException ex){
            System.out.println(ex.getMessage());
        }

        catch (Exception ex) {
         System.out.println(ex.getMessage());
        }
      

    }
}