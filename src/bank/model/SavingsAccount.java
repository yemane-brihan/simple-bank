package bank.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingsAccount extends Account {
    private BigDecimal annualRate;

    public SavingsAccount(String holderName, BigDecimal balance,
            int accountNumber, BigDecimal annualRate)
             {

        super(holderName, balance, accountNumber);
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
               
       adjustBalance(calaculateRateMonthly);

    }

    public String toString(){
        return "" + getAvailableFunds();
    }

}
