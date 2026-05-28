package hotel;

public class RoomService extends HotelService {

    public RoomService(int assignedUserId) {
        super("RS001", "In-Room Dining", 25.0, assignedUserId);
    }

    public RoomService(double baseCost, int assignedUserId) {
        super("RS001", "In-Room Dining", baseCost, assignedUserId);
    }

    // ── HW2: unique cost calculation logic ───────────────────────────────────
    // Room service adds a 10% delivery surcharge on top of the base cost
    @Override
    public double calculateCost() {
        return baseCost * 1.10;
    }

    // ── Homework 3 – Task 12 ─────────────────────────────────────────────────
    public void updateSteps(char[] steps) {
        int i = 0;
        while (i < steps.length) {
            System.out.println("Completing step " + (i + 1) + " (was '" + steps[i] + "')");
            steps[i] = 'X';
            i++;
        }
        System.out.print("All steps completed: ");
        for (char step : steps) System.out.print(step + " ");
        System.out.println();
    }

    @Override
    public String toString() {
        return "RoomService{desc='In-Room Dining', baseCost=$" + baseCost +
               ", totalCost=$" + calculateCost() + '}';
    }
}
