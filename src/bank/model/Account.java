package bank.model;

import java.math.BigDecimal;


public abstract class Account {
    private final int accountNumber;
    private String holderName;
    private BigDecimal balance;
   
    public Account(String holderName, BigDecimal balance, int accountNumber) throws Exception {
        if (holderName == null || holderName.trim().isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        if (balance == null) {
            throw new IllegalArgumentException("Balance shouldnot be null");
        }
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance must not be negative");
        }
        this.holderName = holderName;
        this.balance = balance;
        this.accountNumber = accountNumber;
    }

    public abstract void applyMonthEnd();

    protected void adjustBalace(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public void deposit(BigDecimal amount) throws Exception {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit must be greater than zero.");

        }

        else {
            balance = balance.add(amount);

        }

    }

    public void withdraw(BigDecimal amount) throws Exception {
        if (amount == null) {
            throw new IllegalArgumentException("Withdraw cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw should be greater than zero.");

        }
        if (amount.compareTo(getAvailableFunds()) > 0) {
            throw new IllegalStateException("Insufficient balance");
        } else {
            balance = balance.subtract(amount);
        }
    }

    public BigDecimal getAvailableFunds() {
        return balance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public String getName() {
        return holderName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

  

}