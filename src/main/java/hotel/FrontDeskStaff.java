package hotel;

public class FrontDeskStaff extends Staff {

    public FrontDeskStaff(int userId, String name) {
        super(userId, name, "Front Desk");
    }

    // ── HW2: concrete implementation of abstract performDuties() ────────────
    @Override
    public void performDuties() {
        System.out.println("[FrontDesk] " + getName() + " is checking in guests and managing reservations.");
    }

    // ── Homework 3 – Task 9 ──────────────────────────────────────────────────
    public void handleComplaints(String[] complaints) {
        for (String complaint : complaints) {
            switch (complaint.toLowerCase()) {
                case "wifi":
                    System.out.println("Complaint [wifi]: IT team notified – will fix shortly.");
                    break;
                case "cleanliness":
                    System.out.println("Complaint [cleanliness]: Housekeeping will attend immediately.");
                    break;
                case "noise":
                    System.out.println("Complaint [noise]: We will address the disturbance right away.");
                    break;
                case "temperature":
                    System.out.println("Complaint [temperature]: Maintenance will check your room's system.");
                    break;
                case "food":
                    System.out.println("Complaint [food]: Kitchen staff will be informed.");
                    break;
                default:
                    System.out.println("Complaint [" + complaint + "]: Thank you – we will look into this.");
            }
        }
    }

    @Override
    public String toString() {
        return "FrontDeskStaff{name='" + getName() + "', tasks=" + getTasksCompleted() + '}';
    }
}
