package ParkingPermit;

import java.math.BigDecimal;

public class CarpoolDiscount implements RateModifier {
    public BigDecimal apply(BigDecimal price) {
        return price.multiply(new BigDecimal("0.90"));
    }
}