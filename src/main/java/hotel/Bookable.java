package hotel;

import java.time.LocalDate;

// HW2 – Part 3: Bookable capability interface
// Defines the standard behaviours for any entity that can be booked.
public interface Bookable {
    boolean isAvailableForDates(LocalDate checkIn, LocalDate checkOut);
    void markAsBooked(LocalDate checkIn, LocalDate checkOut);
}
