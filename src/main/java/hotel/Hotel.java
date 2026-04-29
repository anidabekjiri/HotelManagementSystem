package hotel;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private String name;
    private List<Room> rooms;
    private List<Booking> bookings;

    // Constructor
    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    // Add a room to the hotel
    public void addRoom(Room room) {
        rooms.add(room);
    }

    // Make a booking
    public void makeBooking(Booking booking) {
        if (booking.getRoom().isAvailable()) {
            bookings.add(booking);
            booking.getRoom().setAvailable(false);
            System.out.println("Booking successful: " + booking);
        } else {
            System.out.println("Room " + booking.getRoom().getRoomId() + " is not available!");
        }
    }

    // Cancel a booking
    public void cancelBooking(String bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(bookingId)) {
                booking.getRoom().setAvailable(true);
                bookings.remove(booking);
                System.out.println("Booking " + bookingId + " cancelled successfully.");
                return;
            }
        }
        System.out.println("Booking " + bookingId + " not found.");
    }

    // Display all rooms
    public void displayRooms() {
        System.out.println("--- Rooms in " + name + " ---");
        for (Room room : rooms) {
            System.out.println(room);
        }
    }

    // Display all bookings
    public void displayBookings() {
        System.out.println("--- Bookings in " + name + " ---");
        for (Booking booking : bookings) {
            System.out.println(booking);
        }
    }
}
