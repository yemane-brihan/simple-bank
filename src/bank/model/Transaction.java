package bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transaction {
    private final TransactionType transactionType;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final LocalDateTime time;

    public Transaction(TransactionType transactionType, BigDecimal amount, BigDecimal balanceAfter) {
        if (transactionType == null || amount == null) {
            throw new IllegalArgumentException(" Trasaction type or Amount Must not be null");
        }

        this.transactionType = transactionType;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        time = LocalDateTime.now();
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getBalanceAfter() {
        return balanceAfter;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public String toString() {
        return "" + time + ":\nTrasaction Type: " + transactionType + " \nBalance After:" + balanceAfter + "\nAmount: "
                + amount;
    }

}
