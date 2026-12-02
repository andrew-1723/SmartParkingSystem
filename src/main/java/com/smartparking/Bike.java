package com.smartparking;

public class Bike extends Vehicle {
    public Bike(String number, String ownerName) { super(number, ownerName, VehicleType.BIKE); }
    @Override public double getHourlyRate() { return ParkingLot.getInstance().getBikeRate(); }
}
