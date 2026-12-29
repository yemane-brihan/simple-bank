package bank.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;;

public class Transaction {
    private final TransactionType transactionType;
    private final BigDecimal amount;
    private final BigDecimal balanceAfter;
    private final LocalDateTime time;

    public Transaction(TransactionType transactionType, BigDecimal amount, BigDecimal balanceAfter) {
        if (transactionType == null) {
            throw new IllegalArgumentException(" Transaction type  Must not be null");
        }

        if (amount == null) {
            throw new IllegalArgumentException("Amount must not be null");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount must not be negative");
        }

        if (balanceAfter == null) {
            throw new IllegalArgumentException("Balance after must not be null");
        }

        if (balanceAfter.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Balance after must not be negative");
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

  @Override
public String toString() {
    DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    return String.format("%s  %-10s %10s   balance %s",
            time.format(format), transactionType, amount, balanceAfter);
}

}
