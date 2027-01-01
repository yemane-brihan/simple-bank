package bank.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends Account {
    private final BigDecimal annualRate;

    public SavingsAccount(String holderName,int accountNo, BigDecimal balance, BigDecimal annualRate) {

        super(holderName, accountNo,balance);
        if (annualRate == null)
            throw new IllegalArgumentException("rate must not be null");
        if (annualRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("rate must not be negative");
        }
        this.annualRate = annualRate;

    }

    @Override
    public void applyMonthEnd() {
        BigDecimal calaculateRateMonthly = getBalance()
                .multiply(annualRate)
                .divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP);

        adjustBalance(calaculateRateMonthly, TransactionType.INTEREST);

    }

    public String toString() {
        return "Current balance: " + getAvailableFunds();
    }

}
