package bank.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {
    private final int accountNumber;
    private String holderName;
    private BigDecimal balance;
    private final ArrayList<Transaction> transactions = new ArrayList<>();

    public Account(String holderName, BigDecimal balance, int accountNumber) {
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

    protected void adjustBalance(BigDecimal amount, TransactionType transactionType) {
        record(transactionType, amount.abs());
        balance = balance.add(amount);

    }

    public void deposit(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Amount cannot be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit must be greater than zero.");

        }

        else {
            
            balance = balance.add(amount);
            record(TransactionType.DEPOSIT, amount);

        }

    }

    public void withdraw(BigDecimal amount) {
        if (amount == null) {
            throw new IllegalArgumentException("Withdraw cannot be null");
        }

        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Withdraw should be greater than zero.");

        }
        if (amount.compareTo(getAvailableFunds()) > 0) {
            throw new IllegalStateException("Insufficient balance");
        } else {
            record(TransactionType.WITHDRAWAL, amount);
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

    private void record(TransactionType transactionType, BigDecimal amount) {
        transactions.add(new Transaction(transactionType, amount, balance));
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public String getStatement() {
        StringBuilder sb = new StringBuilder();
        sb.append("Account ").append(accountNumber).append(" - ").append(holderName).append("\n");
        for (Transaction t : transactions) {
            sb.append(t).append("\n");
        }
        sb.append("Current balance: ").append(balance);
        return sb.toString();
    }
}