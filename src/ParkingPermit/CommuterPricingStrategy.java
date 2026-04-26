package ParkingPermit;

import java.math.BigDecimal;

public class CommuterPricingStrategy implements PricingStrategy {
    public BigDecimal computeMonthly(PermitSelection sel) {
        BigDecimal base = new BigDecimal("35.00");
        return base.multiply(new BigDecimal("0.85"));
    }
}