package ParkingPermit;

public class PermitSelection {
    private PermitType permitType;
    private VehicleType vehicleType;
    private boolean carpool;
    private int months;

    public PermitSelection(PermitType permitType, VehicleType vehicleType, boolean carpool, int months) {
        this.permitType = permitType;
        this.vehicleType = vehicleType;
        this.carpool = carpool;
        this.months = months;
    }

    public void validate() {
        if (months < 1 || months > 12) {
            throw new InvalidSelectionException("Months must be between 1 and 12");
        }
    }

    public PermitType getPermitType() { return permitType; }
    public VehicleType getVehicleType() { return vehicleType; }
    public boolean isCarpool() { return carpool; }
    public int getMonths() { return months; }
}
