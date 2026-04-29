package hotel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // Create hotel
        Hotel hotel = new Hotel("Grand Hotel");

        // Create and add rooms
        Room room1 = new Room(1, "Standard", 50.0);
        Room room2 = new Room(2, "Deluxe", 100.0);
        Room room3 = new Room(3, "Suite", 200.0);
        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);

        // Create guests
        Guest guest1 = new Guest(1, "John", "Doe", "john@email.com");
        Guest guest2 = new Guest(2, "Jane", "Smith", "jane@email.com");

        // Create and make bookings
        Booking booking1 = new Booking("B001", room1, guest1,
                LocalDate.of(2025, 6, 1), LocalDate.of(2025, 6, 5));
        Booking booking2 = new Booking("B002", room2, guest2,
                LocalDate.of(2025, 6, 10), LocalDate.of(2025, 6, 15));
        hotel.makeBooking(booking1);
        hotel.makeBooking(booking2);

        // Try to book unavailable room
        Booking booking3 = new Booking("B003", room1, guest2,
                LocalDate.of(2025, 6, 2), LocalDate.of(2025, 6, 4));
        hotel.makeBooking(booking3);

        // Create and add services
        RoomService roomService = new RoomService("S001", "In-room dining", 25.0, 2);
        SpaTreatment spa = new SpaTreatment("S002", "Full body massage", 80.0, 90);
        LaundryService laundry = new LaundryService("S003", "Laundry service", 10.0, 3);
        hotel.addService(roomService);
        hotel.addService(spa);
        hotel.addService(laundry);

        // Create and add staff
        FrontDeskStaff frontDesk = new FrontDeskStaff("ST001", "Alice");
        HousekeepingStaff housekeeping = new HousekeepingStaff("ST002", "Bob");
        Manager manager = new Manager("ST003", "Carol");
        hotel.addStaff(frontDesk);
        hotel.addStaff(housekeeping);
        hotel.addStaff(manager);

        // Demonstrate polymorphism - staff performing duties
        System.out.println("--- Staff Duties ---");
        frontDesk.performDuties();
        housekeeping.performDuties();
        manager.performDuties();

        // Demonstrate method overloading
        System.out.println("--- Greetings ---");
        frontDesk.greet();
        frontDesk.greet("John Doe");

        // Calculate total charges using Chargeable interface
        List<Chargeable> chargeableItems = new ArrayList<>();
        chargeableItems.add(booking1);
        chargeableItems.add(roomService);
        chargeableItems.add(spa);
        System.out.println("Total charges: $" + hotel.calculateTotalCharges(chargeableItems));

        // Display everything
        hotel.displayRooms();
        hotel.displayBookings();
        hotel.displayServices();
        hotel.displayStaff();
    }
}
