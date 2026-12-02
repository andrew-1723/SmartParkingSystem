package com.smartparking;

import java.io.Serializable;

public abstract class Vehicle implements Serializable {
    private final String number;
    private final String ownerName;
    private final VehicleType type;

    protected Vehicle(String number, String ownerName, VehicleType type) {
        this.number = number.toUpperCase().trim();
        this.ownerName = ownerName == null ? "Guest" : ownerName.trim();
        this.type = type;
    }

    public String getNumber() { return number; }
    public String getOwnerName() { return ownerName; }
    public VehicleType getType() { return type; }
    public abstract double getHourlyRate();
}
