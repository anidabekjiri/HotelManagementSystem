package hotel;

public class DuplicateRoomException extends Exception {
    public DuplicateRoomException() { super(); }
    public DuplicateRoomException(String message) { super(message); }
}
