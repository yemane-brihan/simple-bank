package bank.model;

import java.math.BigDecimal;

public class CheckingAccount extends Account {
    private final BigDecimal overDraftLimt;
    private final BigDecimal monthlyFee;

    public CheckingAccount(String holderName, BigDecimal balance, int accountNumber, BigDecimal overDraftLimt,
            BigDecimal monthlyFee) throws Exception {
        super(holderName, balance, accountNumber);
        if (monthlyFee == null || overDraftLimt == null) {
            throw new IllegalArgumentException("Monthly fee or overdrafit must not null");
        }

        if (monthlyFee.compareTo(BigDecimal.ZERO) < 0 || overDraftLimt.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Montly fee or overdraft must not negative");
        }
        this.monthlyFee = monthlyFee;
        this.overDraftLimt = overDraftLimt;

    }

    public void applyMonthEnd() {
        BigDecimal fee = monthlyFee.negate();
        adjustBalace(fee);
    }

    @Override
    public BigDecimal getAvailableFunds() {
        return getBalance().add(overDraftLimt);
    }

    public String toString() {
        return "Ba: " + getAvailableFunds();
    }
}
