package ParkingPermit;

import java.math.BigDecimal;

public class PricingCalculator {

    public BigDecimal calculateTotal(PermitSelection sel) {
        sel.validate();

        PricingStrategy strategy;

        if (sel.getPermitType() == PermitType.RESIDENT) {
            strategy = new ResidentPricingStrategy();
        } else {
            strategy = new CommuterPricingStrategy();
        }

        BigDecimal monthly = strategy.computeMonthly(sel);

        // Vehicle modifier
        monthly = sel.getVehicleType().apply(monthly);

        // Carpool
        if (sel.isCarpool()) {
            monthly = new CarpoolDiscount().apply(monthly);
        }

        BigDecimal subtotal = monthly.multiply(new BigDecimal(sel.getMonths()));
        BigDecimal fee = subtotal.multiply(new BigDecimal("0.05"));

        return subtotal.add(fee);
    }
}