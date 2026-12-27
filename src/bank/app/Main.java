package bank.app;

import java.math.BigDecimal;
import java.util.ArrayList;

import bank.model.Account;
import bank.model.CheckingAccount;
import bank.model.SavingsAccount;;

public class Main {
    public static void main(String[] args) {

         ArrayList<Account> accounts = new ArrayList<>();

        BigDecimal bg = new BigDecimal("1000");

        try {
            BigDecimal over = new BigDecimal(400);
            BigDecimal month = new BigDecimal(1600);
            Account account2 = new CheckingAccount("ye", over, 01, over, month);
            // account2.withdraw(new BigDecimal(400));
            // account2.withdraw(new BigDecimal(300));
            // account2.withdraw(new BigDecimal(200));
          
            account2.applyMonthEnd();
         accounts.add(account2);
         
            System.out.println(account2.getAvailableFunds());
            // account2.withdraw(new BigDecimal(1));

            BigDecimal annualRate = new BigDecimal("0.12");
            Account account1 = new SavingsAccount("yemane", bg, 1661853653, annualRate);
          accounts.add(account1);
            account1.applyMonthEnd();
            account1.applyMonthEnd();
            account1.applyMonthEnd();
            account1.applyMonthEnd();
            account1.applyMonthEnd();
            System.out.println(account1.getBalance());

            accounts.add(account1);

        } catch (NumberFormatException ex) {
            System.out.println("Invalid number:" + ex.getMessage());
        } catch (IllegalStateException ex) {
            System.out.println(ex.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }

        catch (Exception ex) {
            System.out.println(ex.getMessage());
        }


        System.out.println("==================================");

        for(Account a:accounts){
            System.out.println(a);
        }

    }
}