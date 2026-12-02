package com.smartparking;

public class Car extends Vehicle {
    public Car(String number, String ownerName) { super(number, ownerName, VehicleType.CAR); }
    @Override public double getHourlyRate() { return ParkingLot.getInstance().getCarRate(); }
}
