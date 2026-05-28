package hotel;

import java.time.LocalDate;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("═══════════════════════════════════════════");
        System.out.println("       HOTEL MANAGEMENT SYSTEM DEMO        ");
        System.out.println("═══════════════════════════════════════════\n");

        // ── Setup ──────────────────────────────────────────────────────────
        Hotel hotel = new Hotel("Grand Hotel");

        StandardRoom room1 = new StandardRoom(1, 50.0);
        DeluxeRoom   room2 = new DeluxeRoom(2, 100.0, 3);
        Room         room3 = new Room(3, "Suite", 200.0, 4);
        Room         room4 = new Room(4, "Standard", 60.0, 2);

        hotel.addRoom(room1);
        hotel.addRoom(room2);
        hotel.addRoom(room3);
        hotel.addRoom(room4);

        Guest guest1 = new Guest(1, "John",  "Doe",   "john@email.com");
        Guest guest2 = new Guest(2, "Jane",  "Smith", "jane@email.com");
        Guest guest3 = new Guest(3, "Alice", "Brown", "alice@email.com");

        hotel.registerGuest(guest1);
        hotel.registerGuest(guest2);
        hotel.registerGuest(guest3);
        hotel.registerGuest(guest1); // duplicate – handled gracefully

        Booking b1 = new Booking("B001", room1, guest1,
                LocalDate.of(2025, 6, 1),  LocalDate.of(2025, 6, 5));
        Booking b2 = new Booking("B002", room2, guest2,
                LocalDate.of(2025, 6, 10), LocalDate.of(2025, 6, 15));
        Booking b3 = new Booking("B003", room3, guest1,
                LocalDate.of(2025, 6, 20), LocalDate.of(2025, 6, 25));

        hotel.makeBooking(b1);
        hotel.makeBooking(b2);
        hotel.makeBooking(b3);

        // ── HW2: Services ──────────────────────────────────────────────────
        System.out.println("\n─── HOMEWORK 2 – Services & Staff ───────────");

        RoomService    roomSvc = new RoomService(1);
        LaundryService laundrySvc = new LaundryService(2);
        SpaTreatment   spaSvc  = new SpaTreatment(80.0, 90, 1);

        hotel.addService(roomSvc);
        hotel.addService(laundrySvc);
        hotel.addService(spaSvc);
        hotel.displayServices();

        // Polymorphic cost calculation via Chargeable interface
        System.out.println("Room service cost:    $" + roomSvc.calculateCost());
        System.out.println("Laundry service cost: $" + laundrySvc.calculateCost());
        System.out.println("Spa treatment cost:   $" + spaSvc.calculateCost());

        // HW2: Universal financial processing
        List<Chargeable> chargeables = new ArrayList<>();
        chargeables.add(b1);
        chargeables.add(roomSvc);
        chargeables.add(spaSvc);
        System.out.printf("Total charges (booking + 2 services): $%.2f%n",
                hotel.calculateTotalCharges(chargeables));

        // HW2: Staff
        FrontDeskStaff   fd = new FrontDeskStaff(10, "Bob");
        HousekeepingStaff hk = new HousekeepingStaff(11, "Carol");
        fd.incrementTasksCompleted();
        fd.incrementTasksCompleted();
        hk.incrementTasksCompleted();

        hotel.addStaff(fd);
        hotel.addStaff(hk);
        hotel.displayStaff();

        // Polymorphic duty execution
        hotel.allStaffPerformDuties();

        // Method overloading
        fd.greet();
        fd.greet("John");

        // ── HOMEWORK 3 ─────────────────────────────────────────────────────
        System.out.println("\n─── HOMEWORK 3 – Control Flow ────────────────");

        // Task 1
        boolean[] week = {true, false, false, false, true, false, true};
        System.out.println("3 consecutive vacant days? " + room1.hasThreeConsecutiveVacantDays(week));

        // Task 2
        User manager = new User(1, "John", "Manager");
        char[] template = {'H','e','l','l','o',' ','*','!'};
        System.out.println("Greeting: " + manager.buildGreeting(template));

        // Task 3
        int[] priorities = {5, 2, 8, 1, 4};
        System.out.println("Highest priority task index: " + fd.getHighestPriorityTaskIndex(priorities));

        // Task 4
        System.out.println("\nDiscount codes on Room 1:");
        room1.applyDiscountCodes(new char[]{'A', 'B'});

        // Task 5
        hotel.printBookedRoomsForUser(manager);

        // Task 6
        BookingManager bm = new BookingManager(hotel.getBookings());
        Room[] allRooms = hotel.getRooms().toArray(new Room[0]);
        System.out.println("First unbooked room: " + bm.getFirstUnbookedRoom(allRooms));

        // Task 7
        HotelService[] svcArray = {
            new RoomService(1), new SpaTreatment(1), new LaundryService(2)
        };
        hotel.calculateServiceCostForUser(svcArray, manager);

        // Task 8
        char[] floorStatus = {'C','D','C','D','D'};
        System.out.println("Dirty rooms: " + hk.countDirtyRooms(floorStatus));

        // Task 9
        fd.handleComplaints(new String[]{"wifi", "noise", "other"});

        // Task 10
        int[] guests = {2, 3, 4, 1};
        System.out.println("Capacity violated? " + room2.checkBedCapacityViolation(guests));

        // Task 11
        laundrySvc.checkWeightLimit(new double[]{5.0, 8.0, 9.5});

        // Task 12
        roomSvc.updateSteps(new char[]{'-', 'P', 'C'});

        // Task 13
        try {
            hotel.addRoomNoDuplicates(new Room(1, "Standard", 50.0));
        } catch (DuplicateRoomException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Task 14
        hotel.printRoomsWithInvalidPricing(new Room[]{
            new Room(10, "Standard", 0), new Room(11, "Deluxe", -5), new Room(12, "Suite", 200)
        });

        // Task 15
        spaSvc.validateDiscountCodes(new char[]{'A', '3', 'Z', '!'});

        // Task 16
        System.out.println("Booked room users:");
        bm.printBookedRoomUsers(allRooms);

        // Task 17
        try {
            hotel.checkRoomCapacity(new Room[]{new Room(20, "Suite", 300, 10)}, 5);
        } catch (RoomCapacityExceededException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Task 18
        try {
            bm.validateBookingDates(
                new String[]{"2025-06-01", "2025-07-10"},
                new String[]{"2025-06-05", "2025-07-05"}
            );
        } catch (InvalidBookingDatesException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // Task 19
        HotelService.applyTierDiscounts(
            new double[]{100.0, 200.0, 150.0},
            new char[]{'A', 'B', 'X'}
        );

        // Task 20
        try {
            hotel.checkDuplicateGuestBookings(allRooms);
        } catch (DuplicateGuestBookingException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ── HOMEWORK 4 & 5 ─────────────────────────────────────────────────
        System.out.println("\n─── HOMEWORK 4 & 5 – Collections & Streams ──");

        System.out.println("Total guests:       " + hotel.getTotalNumberOfGuests());
        System.out.println("Booking B002:       " + hotel.getBookingById("B002"));
        System.out.println("Available rooms:    " + hotel.getAllAvailableRooms());
        System.out.println("Standard rooms:     " + hotel.getRoomsByType("Standard"));
        System.out.println("Rooms above $80:    " + hotel.getRoomsAboveRate(80));
        System.out.println("Guest names:        " + hotel.getAllGuestNames());
        System.out.printf ("Total revenue:      $%.2f%n", hotel.calculateTotalRevenue());
        System.out.println("Most booked type:   " + hotel.getMostFrequentRoomTypeBooked());
        System.out.println("Any room free?      " + hotel.isAnyRoomAvailable());
        System.out.println("Most expensive:     " + hotel.getMostExpensiveRoom());
        System.out.println("Bookings for John:  " + hotel.countBookingsForGuest(guest1));
        System.out.println("Rooms no bookings:  " + hotel.getRoomsWithNoBookings());

        System.out.println("Revenue by type:");
        hotel.getRevenueByRoomType()
             .forEach((type, rev) -> System.out.printf("  %-10s $%.2f%n", type, rev));

        System.out.println("Staff task counts:");
        hotel.getStaffTaskCounts()
             .forEach((s, c) -> System.out.println("  " + s.getName() + ": " + c));

        System.out.println("Guests with multiple bookings: " + hotel.getGuestsWithMultipleBookings());

        // HW4: dynamic discount
        spaSvc.addDiscountCode("SUMMER20", 0.20);
        spaSvc.applyDiscount("SUMMER20");
        spaSvc.applyDiscount("INVALID");

        System.out.println("\nDone! ✓");
    }
}
