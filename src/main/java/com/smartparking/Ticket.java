package com.smartparking;

import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

public class Ticket implements Serializable {
    private static final AtomicInteger SEQ = new AtomicInteger(1000);
    private final String id;
    private final Vehicle vehicle;
    private final String slotId;
    private final LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double fee;
    private boolean paid;

    public Ticket(Vehicle vehicle, String slotId) {
        this.id = "TKT-" + SEQ.incrementAndGet();
        this.vehicle = vehicle; this.slotId = slotId; this.entryTime = LocalDateTime.now();
    }
    public String getId() { return id; }
    public Vehicle getVehicle() { return vehicle; }
    public String getSlotId() { return slotId; }
    public LocalDateTime getEntryTime() { return entryTime; }
    public LocalDateTime getExitTime() { return exitTime; }
    public double getFee() { return fee; }
    public boolean isPaid() { return paid; }
    public void checkout(double fee) { this.exitTime = LocalDateTime.now(); this.fee = fee; this.paid = true; }
    public long getDurationMinutes() { return Duration.between(entryTime, exitTime == null ? LocalDateTime.now() : exitTime).toMinutes(); }
    public String getEntryDisplay() { return entryTime.format(DateTimeFormatter.ofPattern("dd MMM, hh:mm a")); }
    public String getExitDisplay() { return exitTime == null ? "Active" : exitTime.format(DateTimeFormatter.ofPattern("dd MMM, hh:mm a")); }
}
