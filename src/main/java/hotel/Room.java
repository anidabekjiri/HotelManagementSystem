package hotel;

import java.time.LocalDate;
import java.util.Objects;

public class Room implements Bookable {

    private int roomId;
    private String type;
    private double nightlyRate;
    private boolean available;

    // Default constructor
    public Room() {
        this.roomId = 0;
        this.type = "Standard";
        this.nightlyRate = 0.0;
        this.available = true;
    }

    // Parameterized constructor
    public Room(int roomId, String type, double nightlyRate) {
        this.roomId = roomId;
        this.type = type;
        this.nightlyRate = nightlyRate;
        this.available = true;
    }

    // Getters
    public int getRoomId() { return roomId; }
    public String getType() { return type; }
    public double getNightlyRate() { return nightlyRate; }
    public boolean isAvailable() { return available; }

    // Setter for availability
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Bookable interface methods
    @Override
    public boolean isBookedForDates(LocalDate checkIn, LocalDate checkOut) {
        return !available;
    }

    @Override
    public void markAsBooked() {
        this.available = false;
    }

    @Override
    public String toString() {
        return "Room{" +
                "roomId=" + roomId +
                ", type='" + type + '\'' +
                ", nightlyRate=" + nightlyRate +
                ", available=" + available +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Room)) return false;
        Room room = (Room) o;
        return roomId == room.roomId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomId);
    }
}