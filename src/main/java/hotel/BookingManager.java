package hotel;

import java.time.LocalDate;
import java.util.List;

public class BookingManager {

    private List<Booking> bookings;

    public BookingManager(List<Booking> bookings) {
        this.bookings = bookings;
    }

    // ── Homework 3 – Task 6 ──────────────────────────────────────────────────
    // Returns the first unbooked Room. Returns null if all are occupied.
    public Room getFirstUnbookedRoom(Room[] rooms) {
        for (Room room : rooms) {
            if (room.isAvailable()) return room;
        }
        System.out.println("All rooms are currently occupied.");
        return null;
    }

    // ── Homework 3 – Task 16 ─────────────────────────────────────────────────
    // Prints the full name of the guest who booked each room. Skips unbooked rooms.
    public void printBookedRoomUsers(Room[] rooms) {
        for (Room room : rooms) {
            for (Booking booking : bookings) {
                if (booking.getRoom().equals(room)) {
                    System.out.println("Room " + room.getRoomId() +
                            " -> booked by: " + booking.getGuest().getFullName());
                    break;
                }
            }
        }
    }

    // ── Homework 3 – Task 18 ─────────────────────────────────────────────────
    // Validates check-out is after check-in for every pair. Throws checked exception.
    public void validateBookingDates(String[] checkIns, String[] checkOuts)
            throws InvalidBookingDatesException {
        for (int i = 0; i < checkIns.length; i++) {
            LocalDate checkIn  = LocalDate.parse(checkIns[i]);
            LocalDate checkOut = LocalDate.parse(checkOuts[i]);
            if (!checkOut.isAfter(checkIn)) {
                throw new InvalidBookingDatesException(
                        "Invalid dates at index " + i +
                        ": check-out (" + checkOuts[i] +
                        ") must be after check-in (" + checkIns[i] + ").");
            }
        }
        System.out.println("All booking dates are valid.");
    }

    // ── Homework 4 Bonus ─────────────────────────────────────────────────────
    // Returns the first room unbooked starting from the given date.
    public Room getEarliestUnbookedRoom(Room[] rooms, LocalDate startDate) {
        for (Room room : rooms) {
            boolean bookedOnStart = false;
            for (Booking booking : bookings) {
                if (booking.getRoom().equals(room)) {
                    if (!startDate.isBefore(booking.getCheckInDate()) &&
                            startDate.isBefore(booking.getCheckOutDate())) {
                        bookedOnStart = true;
                        break;
                    }
                }
            }
            if (!bookedOnStart) return room;
        }
        System.out.println("No unbooked rooms found from " + startDate);
        return null;
    }
}
