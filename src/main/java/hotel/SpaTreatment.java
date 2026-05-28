package hotel;

// HW2: Third specific service implementation extending abstract HotelService
public class SpaTreatment extends HotelService {

    private int durationMinutes;

    public SpaTreatment(int assignedUserId) {
        super("SP001", "Spa Treatment", 80.0, assignedUserId);
        this.durationMinutes = 60;
    }

    public SpaTreatment(double baseCost, int durationMinutes, int assignedUserId) {
        super("SP001", "Spa Treatment", baseCost, assignedUserId);
        this.durationMinutes = durationMinutes;
    }

    // ── HW2: unique cost calculation logic ───────────────────────────────────
    // Spa charges base cost + $1 per minute of treatment
    @Override
    public double calculateCost() {
        return baseCost + durationMinutes * 1.0;
    }

    public int getDurationMinutes() { return durationMinutes; }

    @Override
    public String toString() {
        return "SpaTreatment{duration=" + durationMinutes + "min, baseCost=$" + baseCost +
               ", totalCost=$" + calculateCost() + '}';
    }
}
