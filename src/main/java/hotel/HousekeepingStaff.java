package hotel;

public class HousekeepingStaff extends Staff {

    public HousekeepingStaff(int userId, String name) {
        super(userId, name, "Housekeeping");
    }

    // ── HW2: concrete implementation of abstract performDuties() ────────────
    @Override
    public void performDuties() {
        System.out.println("[Housekeeping] " + getName() + " is cleaning rooms and restocking supplies.");
    }

    // ── Homework 3 – Task 8 ──────────────────────────────────────────────────
    public int countDirtyRooms(char[] status) {
        int count = 0;
        for (char s : status) {
            if (s == 'D' || s == 'd') count++;
        }
        return count;
    }

    @Override
    public String toString() {
        return "HousekeepingStaff{name='" + getName() + "', tasks=" + getTasksCompleted() + '}';
    }
}
