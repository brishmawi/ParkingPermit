package ParkingPermit;

import java.util.Scanner;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Enter permit type (RESIDENT/COMMUTER): ");
                PermitType permit = PermitType.valueOf(sc.nextLine().toUpperCase());

                System.out.print("Enter vehicle type (CAR/SUV/MOTORCYCLE): ");
                VehicleType vehicle = VehicleType.valueOf(sc.nextLine().toUpperCase());

                System.out.print("Carpool? (Y/N): ");
                boolean carpool = sc.nextLine().equalsIgnoreCase("Y");

                System.out.print("Months (1-12): ");
                int months = Integer.parseInt(sc.nextLine());

                PermitSelection sel = new PermitSelection(permit, vehicle, carpool, months);

                PricingCalculator calc = new PricingCalculator();
                BigDecimal total = calc.calculateTotal(sel);

                Receipt.print(sel, total);
                break;

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("Please try again.\n");
            }
        }

        sc.close();
    }
}