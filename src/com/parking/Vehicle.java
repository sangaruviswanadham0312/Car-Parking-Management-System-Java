package com.parking;

import java.time.LocalDateTime;

public class Vehicle {
    private String licensePlate;
    private String vehicleType; 
    private String ownerName;
    private LocalDateTime entryTime;
    public Vehicle(String licensePlate, String vehicleType, String ownerName) {
        this.licensePlate = licensePlate.toUpperCase();
        this.vehicleType = vehicleType.toUpperCase();
        this.ownerName = ownerName;
        this.entryTime = LocalDateTime.now();
    }
    public String getLicensePlate() { return licensePlate; }
    public String getVehicleType() { return vehicleType; }
    public String getOwnerName() { return ownerName; }
    public LocalDateTime getEntryTime() { return entryTime; }
}