package com.smartparking;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record LogEntry(LocalDateTime time, String action, String details) implements Serializable {
    public String display() { return time.format(DateTimeFormatter.ofPattern("dd MMM yyyy  HH:mm")) + "  •  " + action + "  •  " + details; }
}
