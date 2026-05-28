package hotel;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

// HW2: Room now implements Bookable
public class Room implements Bookable {

    private int roomId;
    private String type;
    private double nightlyRate;
    private boolean available;
    private int capacity;
    private User assignedUser;
    private Map<LocalDate, Boolean> occupancyMap; // HW4: granular daily tracking

    public Room() {
        this.roomId       = 0;
        this.type         = "Standard";
        this.nightlyRate  = 0.0;
        this.available    = true;
        this.capacity     = 2;
        this.occupancyMap = new HashMap<>();
    }

    public Room(int roomId, String type, double nightlyRate) {
        this.roomId       = roomId;
        this.type         = type;
        this.nightlyRate  = nightlyRate;
        this.available    = true;
        this.capacity     = 2;
        this.occupancyMap = new HashMap<>();
    }

    public Room(int roomId, String type, double nightlyRate, int capacity) {
        this.roomId       = roomId;
        this.type         = type;
        this.nightlyRate  = nightlyRate;
        this.available    = true;
        this.capacity     = capacity;
        this.occupancyMap = new HashMap<>();
    }

    // ── Homework 3 – Task 1 ──────────────────────────────────────────────────
    public boolean hasThreeConsecutiveVacantDays(boolean[] occupancy) {
        int count = 0;
        for (boolean occupied : occupancy) {
            if (!occupied) {
                count++;
                if (count >= 3) return true;
            } else {
                count = 0;
            }
        }
        return false;
    }

    // ── Bookable interface (HW2) ─────────────────────────────────────────────
    @Override
    public boolean isAvailableForDates(LocalDate checkIn, LocalDate checkOut) {
        LocalDate date = checkIn;
        while (date.isBefore(checkOut)) {
            if (occupancyMap.getOrDefault(date, false)) return false;
            date = date.plusDays(1);
        }
        return true;
    }

    @Override
    public void markAsBooked(LocalDate checkIn, LocalDate checkOut) {
        LocalDate date = checkIn;
        while (date.isBefore(checkOut)) {
            occupancyMap.put(date, true);
            date = date.plusDays(1);
        }
        this.available = false;
    }

    public void cancelDates(LocalDate checkIn, LocalDate checkOut) {
        LocalDate date = checkIn;
        while (date.isBefore(checkOut)) {
            occupancyMap.put(date, false);
            date = date.plusDays(1);
        }
        this.available = true;
    }

    // Getters / Setters
    public int getRoomId()                  { return roomId; }
    public String getType()                 { return type; }
    public double getNightlyRate()          { return nightlyRate; }
    public boolean isAvailable()            { return available; }
    public int getCapacity()                { return capacity; }
    public User getAssignedUser()           { return assignedUser; }
    public Map<LocalDate, Boolean> getOccupancyMap() { return occupancyMap; }

    public void setAvailable(boolean available)     { this.available = available; }
    public void setNightlyRate(double nightlyRate)  { this.nightlyRate = nightlyRate; }
    public void setCapacity(int capacity)           { this.capacity = capacity; }
    public void setAssignedUser(User user)          { this.assignedUser = user; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Room)) return false;
        Room room = (Room) o;
        return roomId == room.roomId;
    }

    @Override
    public int hashCode() { return Objects.hash(roomId); }

    @Override
    public String toString() {
        return "Room{roomId=" + roomId + ", type='" + type + "', nightlyRate=" + nightlyRate + ", available=" + available + '}';
    }
}
