package bank.app;

import java.math.BigDecimal;

import bank.model.Account;
import bank.model.SavingsAccount;;

public class Main {
    public static void main(String[] args) {
        BigDecimal bg = new BigDecimal("1000");

        try {
            BigDecimal annualRate = new BigDecimal("0.12");
            Account account1 = new SavingsAccount("yemane", bg, 1661853653, annualRate);
            account1.applyMonthEnd();
             account1.applyMonthEnd();
              account1.applyMonthEnd();
               account1.applyMonthEnd();
                account1.applyMonthEnd();
            System.out.println(account1.getBalance());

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

    }
}