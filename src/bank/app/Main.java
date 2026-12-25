package bank.app;

import java.math.BigDecimal;

import bank.model.Account;

public class Main {
    public static void main(String[] args) {
        BigDecimal bg = new BigDecimal("100");

        try {
            Account account1 = new Account("yemane", bg, 1661853653);
            account1.deposit(null);
            System.out.println(account1.getBalance());
            account1.withdraw(new BigDecimal(""));
            System.out.println(account1.getBalance());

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