package hotel;

public class DuplicateGuestBookingException extends Exception {
    public DuplicateGuestBookingException() { super(); }
    public DuplicateGuestBookingException(String message) { super(message); }
}
