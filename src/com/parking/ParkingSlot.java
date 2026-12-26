package com.parking;

public class ParkingSlot {
    private int slotNumber;
    private Vehicle vehicle;

    public ParkingSlot(int slotNumber) {
        this.slotNumber = slotNumber;
        this.vehicle = null;
    }
    public int getSlotNumber() { return slotNumber; }
    public Vehicle getVehicle() { return vehicle; }
    public boolean isOccupied() { return vehicle != null; }

    public void park(Vehicle vehicle) {
        this.vehicle = vehicle;
    }
    public Vehicle removeVehicle() {
        Vehicle removed = this.vehicle;
        this.vehicle = null;
        return removed;
    }
    @Override
    public String toString() {
        if (isOccupied()) {
            return String.format("Slot %2d | OCCUPIED | %-12s | %-5s | Owner: %s",
                    slotNumber, vehicle.getLicensePlate(), vehicle.getVehicleType(), vehicle.getOwnerName());
        } else {
            return String.format("Slot %2d | EMPTY", slotNumber);
        }
    }
}