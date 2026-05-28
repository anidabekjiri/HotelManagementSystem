package hotel;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Hotel {

    private String name;
    private List<Room>           rooms;
    private List<Booking>        bookings;
    private Set<Guest>           guests;       // HW4: Set prevents duplicates
    private Map<String, Booking> bookingsMap;  // HW4: fast lookup by ID
    private List<HotelService>   services;     // HW2: manage all service types uniformly
    private List<Staff>          staffList;    // HW2: manage all staff roles uniformly

    public Hotel(String name) {
        this.name        = name;
        this.rooms       = new ArrayList<>();
        this.bookings    = new ArrayList<>();
        this.guests      = new HashSet<>();
        this.bookingsMap = new HashMap<>();
        this.services    = new ArrayList<>();
        this.staffList   = new ArrayList<>();
    }

    // ════════════════════════════════════════════════════════════════════════
    //  ORIGINAL METHODS
    // ════════════════════════════════════════════════════════════════════════

    public void addRoom(Room room) { rooms.add(room); }

    public void makeBooking(Booking booking) {
        if (booking.getRoom().isAvailable()) {
            bookings.add(booking);
            bookingsMap.put(booking.getBookingId(), booking);
            booking.getRoom().setAvailable(false);
            System.out.println("Booking successful: " + booking);
        } else {
            System.out.println("Room " + booking.getRoom().getRoomId() + " is not available!");
        }
    }

    public void cancelBooking(String bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId().equals(bookingId)) {
                booking.getRoom().setAvailable(true);
                bookings.remove(booking);
                bookingsMap.remove(bookingId);
                System.out.println("Booking " + bookingId + " cancelled.");
                return;
            }
        }
        System.out.println("Booking " + bookingId + " not found.");
    }

    public void displayRooms() {
        System.out.println("--- Rooms in " + name + " ---");
        for (Room room : rooms) System.out.println(room);
    }

    public void displayBookings() {
        System.out.println("--- Bookings in " + name + " ---");
        for (Booking booking : bookings) System.out.println(booking);
    }

    // ════════════════════════════════════════════════════════════════════════
    //  HOMEWORK 2 – Service & Staff management
    // ════════════════════════════════════════════════════════════════════════

    // Add any service (works for RoomService, LaundryService, SpaTreatment etc.)
    public void addService(HotelService service) { services.add(service); }

    // Display all services uniformly through the abstract parent type
    public void displayServices() {
        System.out.println("--- Services in " + name + " ---");
        for (HotelService service : services) System.out.println(service);
    }

    // Add any staff member (works for FrontDeskStaff, HousekeepingStaff etc.)
    public void addStaff(Staff staff) { staffList.add(staff); }

    // Display all staff uniformly
    public void displayStaff() {
        System.out.println("--- Staff in " + name + " ---");
        for (Staff staff : staffList) System.out.println(staff);
    }

    // HW2: Have all staff perform their duties (polymorphism)
    public void allStaffPerformDuties() {
        for (Staff staff : staffList) staff.performDuties();
    }

    // HW2 Part 4.3: Universal financial processing using Chargeable interface
    public double calculateTotalCharges(List<Chargeable> items) {
        double total = 0;
        for (Chargeable item : items) total += item.calculateCost();
        return total;
    }

    // ════════════════════════════════════════════════════════════════════════
    //  HOMEWORK 3
    // ════════════════════════════════════════════════════════════════════════

    public void printBookedRoomsForUser(User user) {
        System.out.println("Booked rooms for '" + user.getName() + "':");
        boolean found = false;
        for (Booking b : bookings) {
            if (b.getGuest().getGuestId() == user.getUserId()) {
                System.out.println("  " + b.getRoom());
                found = true;
            }
        }
        if (!found) System.out.println("  No booked rooms found.");
    }

    public void calculateServiceCostForUser(HotelService[] svcs, User user) {
        double total = 0;
        for (HotelService s : svcs) {
            if (s.getAssignedUserId() == user.getUserId()) total += s.getBaseCost();
        }
        System.out.printf("Total service cost for '%s': $%.2f%n", user.getName(), total);
    }

    public void addRoomNoDuplicates(Room room) throws DuplicateRoomException {
        for (Room r : rooms) {
            if (r.getRoomId() == room.getRoomId()) {
                throw new DuplicateRoomException("Room ID " + room.getRoomId() + " already exists.");
            }
        }
        rooms.add(room);
        System.out.println("Room " + room.getRoomId() + " added.");
    }

    public void printRoomsWithInvalidPricing(Room[] roomsToCheck) {
        System.out.println("Rooms with invalid pricing:");
        boolean found = false;
        for (Room r : roomsToCheck) {
            if (r.getNightlyRate() <= 0) {
                System.out.println("  Room " + r.getRoomId() + " – $" + r.getNightlyRate());
                found = true;
            }
        }
        if (!found) System.out.println("  All rooms have valid pricing.");
    }

    public void checkRoomCapacity(Room[] roomsToCheck, int maxCapacity) throws RoomCapacityExceededException {
        for (Room r : roomsToCheck) {
            if (r.getCapacity() > maxCapacity) {
                throw new RoomCapacityExceededException(
                        "Room " + r.getRoomId() + " capacity " + r.getCapacity() + " > max " + maxCapacity);
            }
        }
        System.out.println("All rooms within allowed capacity.");
    }

    public void checkDuplicateGuestBookings(Room[] roomsToCheck) throws DuplicateGuestBookingException {
        Set<Integer> seen = new HashSet<>();
        for (Room room : roomsToCheck) {
            for (Booking b : bookings) {
                if (b.getRoom().equals(room)) {
                    int gid = b.getGuest().getGuestId();
                    if (!seen.add(gid)) {
                        throw new DuplicateGuestBookingException("Duplicate booking for guest ID: " + gid);
                    }
                }
            }
        }
        System.out.println("No duplicate guest bookings found.");
    }

    // ════════════════════════════════════════════════════════════════════════
    //  HOMEWORK 4 & 5 – Collections + Stream API
    // ════════════════════════════════════════════════════════════════════════

    public void registerGuest(Guest guest) {
        if (!guests.add(guest)) System.out.println("Already registered: " + guest.getFullName());
        else System.out.println("Guest registered: " + guest.getFullName());
    }

    public Booking getBookingById(String bookingId)  { return bookingsMap.get(bookingId); }
    public int getTotalNumberOfGuests()              { return guests.size(); }

    public List<Room> getAllAvailableRooms() {
        return rooms.stream().filter(Room::isAvailable).collect(Collectors.toList());
    }

    public List<Room> getRoomsByType(String type) {
        return rooms.stream().filter(r -> r.getType().equalsIgnoreCase(type)).collect(Collectors.toList());
    }

    public List<Room> getRoomsAboveRate(double minRate) {
        return rooms.stream().filter(r -> r.getNightlyRate() > minRate).collect(Collectors.toList());
    }

    public List<String> getAllGuestNames() {
        return guests.stream().map(Guest::getFullName).collect(Collectors.toList());
    }

    public double calculateTotalRevenue() {
        return bookings.stream().mapToDouble(Booking::calculateCost).sum();
    }

    public List<Room> getAvailableRooms(LocalDate checkIn, LocalDate checkOut) {
        return rooms.stream()
                .filter(room -> bookings.stream()
                        .filter(b -> b.getRoom().equals(room))
                        .noneMatch(b -> checkIn.isBefore(b.getCheckOutDate())
                                     && checkOut.isAfter(b.getCheckInDate())))
                .collect(Collectors.toList());
    }

    public Map<Guest, List<Booking>> getBookingsByGuest() {
        return bookings.stream().collect(Collectors.groupingBy(Booking::getGuest));
    }

    public String getMostFrequentRoomTypeBooked() {
        return bookings.stream()
                .collect(Collectors.groupingBy(b -> b.getRoom().getType(), Collectors.counting()))
                .entrySet().stream().max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey).orElse("No bookings yet");
    }

    public Set<Guest> getGuestsWithMultipleBookings() {
        return getBookingsByGuest().entrySet().stream()
                .filter(e -> e.getValue().size() > 1)
                .map(Map.Entry::getKey).collect(Collectors.toSet());
    }

    public Map<Staff, Integer> getStaffTaskCounts() {
        return staffList.stream().collect(Collectors.toMap(s -> s, Staff::getTasksCompleted));
    }

    public Room getMostExpensiveRoom() {
        return rooms.stream().max(Comparator.comparingDouble(Room::getNightlyRate)).orElse(null);
    }

    public boolean isAnyRoomAvailable() {
        return rooms.stream().anyMatch(Room::isAvailable);
    }

    public long countBookingsForGuest(Guest guest) {
        return bookings.stream().filter(b -> b.getGuest().equals(guest)).count();
    }

    public Map<String, Double> getRevenueByRoomType() {
        return bookings.stream().collect(Collectors.groupingBy(
                b -> b.getRoom().getType(), Collectors.summingDouble(Booking::calculateCost)));
    }

    public List<Room> getRoomsWithNoBookings() {
        Set<Room> booked = bookings.stream().map(Booking::getRoom).collect(Collectors.toSet());
        return rooms.stream().filter(r -> !booked.contains(r)).collect(Collectors.toList());
    }

    // Getters
    public String getName()                  { return name; }
    public List<Room> getRooms()             { return rooms; }
    public List<Booking> getBookings()       { return bookings; }
    public Set<Guest> getGuests()            { return guests; }
    public List<HotelService> getServices()  { return services; }
    public List<Staff> getStaffList()        { return staffList; }
}
