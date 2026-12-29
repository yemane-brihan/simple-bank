package bank.model;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
    private final BigDecimal overdraftLimit;
    private final BigDecimal monthlyFee;

    public CheckingAccount(String holderName, BigDecimal balance, int accountNumber, BigDecimal overdraftLimt,
            BigDecimal monthlyFee) {
        super(holderName, balance, accountNumber);
        if (monthlyFee == null || overdraftLimt == null) {
            throw new IllegalArgumentException("Monthly fee or overdraftLimt must not null");
        }

        if (monthlyFee.compareTo(BigDecimal.ZERO) < 0 || overdraftLimt.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Monthly fee or overdraftLimt must not negative");
        }
        this.monthlyFee = monthlyFee;
        this.overdraftLimit = overdraftLimt;

    }

    public void applyMonthEnd() {
        BigDecimal fee = monthlyFee.negate();
        adjustBalance(fee, TransactionType.FEE);
    }

    @Override
    public BigDecimal getAvailableFunds() {
        return getBalance().add(overdraftLimit);
    }

    public String toString() {
        return "Ba: " + getAvailableFunds();
    }
}
