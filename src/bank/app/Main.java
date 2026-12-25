package bank.app;

import java.math.BigDecimal;

import bank.model.Account;

public class Main {
    public static void main(String[] args) {
        BigDecimal bg = new BigDecimal("0");
        
    Account account1 = new Account("yemane", bg, 1661853653);
    try{
        account1.deposit(new BigDecimal("1000"));
    }catch(Exception ex){
     System.out.println(ex.getMessage());
    }
    System.out.println(account1.getBalace());

    try{
        account1.withdraw(new BigDecimal("-90"));
    }catch(Exception ex){
        System.out.println(ex.getMessage());
    }

System.out.println(account1.getBalace());
}
}