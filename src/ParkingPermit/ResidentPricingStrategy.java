package ParkingPermit;

import java.math.BigDecimal;

public class ResidentPricingStrategy implements PricingStrategy {
    public BigDecimal computeMonthly(PermitSelection sel) {
        return new BigDecimal("45.00");
    }
}