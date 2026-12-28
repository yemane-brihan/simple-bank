package bank.model;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
    private final BigDecimal overdraftLimit;
    private final BigDecimal monthlyFee;

    public CheckingAccount(String holderName, BigDecimal balance, int accountNumber, BigDecimal overDraftLimt,
            BigDecimal monthlyFee) {
        super(holderName, balance, accountNumber);
        if (monthlyFee == null || overDraftLimt == null) {
            throw new IllegalArgumentException("Monthly fee or overdrafit must not null");
        }

        if (monthlyFee.compareTo(BigDecimal.ZERO) < 0 || overDraftLimt.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Montly fee or overdraft must not negative");
        }
        this.monthlyFee = monthlyFee;
        this.overdraftLimit = overDraftLimt;

        applyMonthEnd();

    }

    public void applyMonthEnd() {
        BigDecimal fee = monthlyFee.negate();
        adjustBalance(fee);
    }

    @Override
    public BigDecimal getAvailableFunds() {
        return getBalance().add(overdraftLimit);
    }

    public String toString() {
        return "Ba: " + getAvailableFunds();
    }
}
