package hotel;

// HW2: Staff is now abstract. Subclasses must implement performDuties().
public abstract class Staff extends User {

    private int tasksCompleted; // HW4

    public Staff(int userId, String name, String role) {
        super(userId, name, role);
        this.tasksCompleted = 0;
    }

    // ── HW2: abstract duty – each staff role implements its own behaviour ────
    public abstract void performDuties();

    // ── HW2: method overloading (flexibility with/without guest name) ────────
    public void greet() {
        System.out.println("Hello! I am " + getName() + ", your " + getRole() + ".");
    }

    public void greet(String guestName) {
        System.out.println("Hello " + guestName + "! I am " + getName() + ", your " + getRole() + ".");
    }

    // ── Homework 3 – Task 3 ──────────────────────────────────────────────────
    public int getHighestPriorityTaskIndex(int[] priorities) {
        if (priorities == null || priorities.length == 0) return -1;
        int minIndex = 0;
        for (int i = 1; i < priorities.length; i++) {
            if (priorities[i] < priorities[minIndex]) minIndex = i;
        }
        return minIndex;
    }

    // ── Homework 4 ───────────────────────────────────────────────────────────
    public void incrementTasksCompleted() { tasksCompleted++; }
    public int getTasksCompleted()        { return tasksCompleted; }

    @Override
    public String toString() {
        return "Staff{name='" + getName() + "', role='" + getRole() + "', tasks=" + tasksCompleted + '}';
    }
}
