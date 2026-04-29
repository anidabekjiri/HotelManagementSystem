package hotel;

import java.util.ArrayList;
import java.util.List;

public class Hotel {

    private String name;
    private List<Room> rooms;
    private List<Booking> bookings;
    private List<HotelService> services;
    private List<Staff> staff;

    // Constructor
    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.services = new ArrayList<>();
        this.staff = new ArrayList<>();
    }

    // Add a room
    public void addRoom(Room room) {
        rooms.add(room);
    }

    // Add a service
    public void addService(HotelService service) {
        services.add(service);
    }

    // Add staff
    public void addStaff(Staff staffMember) {
        staff.add(staffMember);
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

    // Calculate total charges for any Chargeable items
    public double calculateTotalCharges(List<Chargeable> items) {
        double total = 0;
        for (Chargeable item : items) {
            total += item.getCost();
        }
        return total;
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

    // Display all services
    public void displayServices() {
        System.out.println("--- Services in " + name + " ---");
        for (HotelService service : services) {
            System.out.println(service);
        }
    }

    // Display all staff
    public void displayStaff() {
        System.out.println("--- Staff in " + name + " ---");
        for (Staff staffMember : staff) {
            System.out.println(staffMember);
        }
    }
}