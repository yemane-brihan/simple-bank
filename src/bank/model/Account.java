package bank.model;

import java.math.BigDecimal;

public class Account {
    private final int accountNumber;
    private String name;
    private BigDecimal balance;

    public Account(String name, BigDecimal balance, int accountNumber) {
        if(name!=null)
        this.name = name;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public void deposit(BigDecimal amount) throws Exception {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposite should be greater than zero.");

        }

        else{
         balance=   balance.add(amount);
        
        }

    }

    public void withdraw(BigDecimal amount)throws Exception{
        if(amount.compareTo(balance)>0){
            throw new IllegalStateException("Insufficeint balance");
        }
        if(amount.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Withdraw should be greater than zero.");

        }
        else{
            balance = balance.subtract(amount);
        }
    }

    public BigDecimal getBalace(){
        return balance;
    }

}