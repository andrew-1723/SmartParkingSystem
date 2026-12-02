package com.smartparking;

import java.io.Serializable;
import java.util.*;

public class ParkingFloor implements Serializable {
    private final int number;
    private final List<ParkingSlot> slots = new ArrayList<>();

    public ParkingFloor(int number) {
        this.number = number;
        for (int i = 1; i <= 12; i++) {
            VehicleType type = i <= 8 ? VehicleType.CAR : VehicleType.BIKE;
            slots.add(new ParkingSlot("F" + number + "-" + String.format("%02d", i), type));
        }
    }
    public int getNumber() { return number; }
    public List<ParkingSlot> getSlots() { return Collections.unmodifiableList(slots); }
}
