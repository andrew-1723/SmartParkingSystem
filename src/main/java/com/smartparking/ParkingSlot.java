package com.smartparking;

import java.io.Serializable;

public class ParkingSlot implements Serializable {
    private final String id;
    private final VehicleType type;
    private boolean occupied;
    private boolean blocked;
    private String ticketId;

    public ParkingSlot(String id, VehicleType type) { this.id = id; this.type = type; }
    public String getId() { return id; }
    public VehicleType getType() { return type; }
    public boolean isOccupied() { return occupied; }
    public boolean isBlocked() { return blocked; }
    public String getTicketId() { return ticketId; }
    public synchronized boolean assign(String ticketId) {
        if (occupied || blocked) return false;
        occupied = true; this.ticketId = ticketId; return true;
    }
    public synchronized void release() { occupied = false; ticketId = null; }
    public synchronized void setBlocked(boolean blocked) { if (!occupied) this.blocked = blocked; }
}
