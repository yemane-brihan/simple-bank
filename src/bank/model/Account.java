package bank.model;

import java.math.BigDecimal;

public class Account {
    private final int accountNumber;
    private String name;
    private BigDecimal balance;

    public Account(String name, BigDecimal balance, int accountNumber) throws Exception {
        if (name == null||name.trim().isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
          if(balance ==null){
            throw new IllegalArgumentException("Balance shouldnot be null");
          }
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance must not be negative");
        }
        this.name = name;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public void deposit(BigDecimal amount) throws Exception {
        if(amount ==null){
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposite should be greater than zero.");

        }

        else {
            balance = balance.add(amount);

        }

    }

    public void withdraw(BigDecimal amount) throws Exception {
        if(amount ==null){
            throw new IllegalArgumentException("Withdraw cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw should be greater than zero.");

        }
        if (amount.compareTo(balance) > 0) {
            throw new IllegalStateException("Insufficeint balance");
        } else {
            balance = balance.subtract(amount);
        }
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getName() {
        return name;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

}