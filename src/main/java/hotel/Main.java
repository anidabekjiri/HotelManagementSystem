package hotel;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // Create hotel
        Hotel hotel = new Hotel("Grand Hotel");

        // Create rooms
        Room room1 = new Room(1, "Standard", 50.0);
        Room room2 = new Room(2, "Deluxe", 100.0);
        Room room3 = new Room(3, "Suite", 200.0);

        // Add rooms to hotel
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);

        // Create guests
        Guest guest1 = new Guest(1, "John", "Doe", "john@email.com");
        Guest guest2 = new Guest(2, "Jane", "Smith", "jane@email.com");

        // Create bookings
        Booking booking1 = new Booking("B001", room1, guest1,
                LocalDate.of(2025, 6, 1),
                LocalDate.of(2025, 6, 5));

        Booking booking2 = new Booking("B002", room2, guest2,
                LocalDate.of(2025, 6, 10),
                LocalDate.of(2025, 6, 15));

        // Make bookings
        hotel.makeBooking(booking1);
        hotel.makeBooking(booking2);

        // Try to book an already booked room
        Booking booking3 = new Booking("B003", room1, guest2,
                LocalDate.of(2025, 6, 2),
                LocalDate.of(2025, 6, 4));
        hotel.makeBooking(booking3);

        // Display all rooms and bookings
        hotel.displayRooms();
        hotel.displayBookings();

        // Cancel a booking
        hotel.cancelBooking("B001");

        // Display again after cancellation
        hotel.displayRooms();
        hotel.displayBookings();
    }
}
