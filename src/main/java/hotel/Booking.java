package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking implements Chargeable {

    private String bookingId;
    private Room room;
    private Guest guest;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    // Constructor
    public Booking(String bookingId, Room room, Guest guest, LocalDate checkInDate, LocalDate checkOutDate) {
        this.bookingId = bookingId;
        this.room = room;
        this.guest = guest;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    // Getters
    public String getBookingId() { return bookingId; }
    public Room getRoom() { return room; }
    public Guest getGuest() { return guest; }
    public LocalDate getCheckInDate() { return checkInDate; }
    public LocalDate getCheckOutDate() { return checkOutDate; }

    // Calculate total cost (nights x nightly rate)
    public double calculateTotalCost() {
        long nights = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        return nights * room.getNightlyRate();
    }

    // Chargeable interface method
    @Override
    public double getCost() {
        return calculateTotalCost();
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId='" + bookingId + '\'' +
                ", room=" + room.getRoomId() +
                ", guest=" + guest.getFullName() +
                ", checkIn=" + checkInDate +
                ", checkOut=" + checkOutDate +
                ", totalCost=" + calculateTotalCost() +
                '}';
    }
}