package com.smartparking;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;

public class ParkingLot implements Serializable {
    private static ParkingLot instance;
    private final List<ParkingFloor> floors = new ArrayList<>();
    private final LinkedHashMap<String, Ticket> activeTickets = new LinkedHashMap<>();
    private final List<Ticket> completedTickets = new ArrayList<>();
    private final List<LogEntry> logs = new ArrayList<>();
    private double carRate = 50;
    private double bikeRate = 25;

    private ParkingLot() { for (int i = 1; i <= 3; i++) floors.add(new ParkingFloor(i)); log("SYSTEM", "Smart Parking system initialized"); }
    public static synchronized ParkingLot getInstance() { if (instance == null) instance = load(); return instance; }
    private static ParkingLot load() {
        Path p = Paths.get("parking-data.dat");
        if (Files.exists(p)) try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(p))) {
            ParkingLot lot = (ParkingLot) in.readObject(); instance = lot; return lot;
        } catch (Exception ignored) {}
        return new ParkingLot();
    }
    public synchronized void save() { try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(Paths.get("parking-data.dat")))) { out.writeObject(this); } catch (IOException ignored) {} }
    public List<ParkingFloor> getFloors() { return Collections.unmodifiableList(floors); }
    public Map<String, Ticket> getActiveTickets() { return Collections.unmodifiableMap(activeTickets); }
    public List<Ticket> getCompletedTickets() { return Collections.unmodifiableList(completedTickets); }
    public List<LogEntry> getLogs() { return Collections.unmodifiableList(logs); }
    public double getCarRate() { return carRate; }
    public double getBikeRate() { return bikeRate; }
    public void setRates(double car, double bike) { carRate = car; bikeRate = bike; log("SETTINGS", "Tariff updated: Car ₹" + car + ", Bike ₹" + bike); save(); }

    public synchronized Ticket park(Vehicle vehicle) {
        for (ParkingFloor floor : floors) for (ParkingSlot slot : floor.getSlots()) {
            if (slot.getType() == vehicle.getType() && !slot.isOccupied() && !slot.isBlocked()) {
                Ticket t = new Ticket(vehicle, slot.getId());
                if (slot.assign(t.getId())) { activeTickets.put(t.getId(), t); log("ENTRY", vehicle.getNumber() + " → " + slot.getId()); save(); return t; }
            }
        }
        return null;
    }
    public synchronized Ticket findActive(String id) { return activeTickets.get(id.trim().toUpperCase()); }
    public synchronized double checkout(String id) {
        Ticket t = findActive(id); if (t == null) return -1;
        long minutes = Math.max(1, t.getDurationMinutes());
        double hourly = t.getVehicle().getHourlyRate();
        // Minimum billing is one full hour. Any partial hour is rounded up.
        double billableHours = Math.max(1, (long) Math.ceil(minutes / 60.0));
        double fee = billableHours * hourly;
        t.checkout(fee); activeTickets.remove(t.getId()); completedTickets.add(t);
        for (ParkingFloor f : floors) for (ParkingSlot s : f.getSlots()) if (s.getId().equals(t.getSlotId())) s.release();
        log("EXIT", t.getVehicle().getNumber() + " paid ₹" + String.format("%.2f", fee) + " • " + t.getSlotId()); save(); return fee;
    }
    public synchronized boolean setSlotBlocked(String id, boolean blocked) {
        for (ParkingFloor f : floors) for (ParkingSlot s : f.getSlots()) if (s.getId().equals(id)) { s.setBlocked(blocked); log("SLOT", id + (blocked ? " blocked" : " reopened")); save(); return true; }
        return false;
    }
    public int totalSlots() { return floors.stream().mapToInt(f -> f.getSlots().size()).sum(); }
    public int occupiedSlots() { return (int) floors.stream().flatMap(f -> f.getSlots().stream()).filter(ParkingSlot::isOccupied).count(); }
    public int availableSlots() { return totalSlots() - occupiedSlots(); }
    public double revenue() { return completedTickets.stream().mapToDouble(Ticket::getFee).sum(); }
    public void log(String action, String details) { logs.add(0, new LogEntry(LocalDateTime.now(), action, details)); if (logs.size() > 200) logs.remove(logs.size()-1); }
}
