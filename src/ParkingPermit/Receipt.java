package ParkingPermit;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Receipt {
    public static void print(PermitSelection sel, BigDecimal total) {
        System.out.println("===== PARKING PERMIT RECEIPT =====");
        System.out.println("Permit: " + sel.getPermitType());
        System.out.println("Vehicle: " + sel.getVehicleType());
        System.out.println("Carpool: " + (sel.isCarpool() ? "Yes" : "No"));
        System.out.println("Months: " + sel.getMonths());
        System.out.println("----------------------------------");
        System.out.println("Total: $" + total.setScale(2, RoundingMode.HALF_UP));
    }
}