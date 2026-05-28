package hotel;

public class LaundryService extends HotelService {

    private static final double WEIGHT_LIMIT_KG = 20.0;
    private static final double COST_PER_KG     = 2.5;

    public LaundryService(int assignedUserId) {
        super("LS001", "Laundry Service", 15.0, assignedUserId);
    }

    public LaundryService(double baseCost, int assignedUserId) {
        super("LS001", "Laundry Service", baseCost, assignedUserId);
    }

    // ── HW2: unique cost calculation logic ───────────────────────────────────
    // Laundry charges base cost + $2.50 per kg
    @Override
    public double calculateCost() {
        return baseCost + COST_PER_KG;
    }

    // ── Homework 3 – Task 11 ─────────────────────────────────────────────────
    public void checkWeightLimit(double[] weights) {
        double total = 0;
        for (double weight : weights) total += weight;
        System.out.printf("Total laundry weight: %.2f kg%n", total);
        if (total > WEIGHT_LIMIT_KG) {
            System.out.println("WARNING: Weight limit exceeded! Max is " + WEIGHT_LIMIT_KG + " kg.");
        } else {
            System.out.println("Weight is within the allowed limit.");
        }
    }

    @Override
    public String toString() {
        return "LaundryService{desc='Laundry Service', baseCost=$" + baseCost +
               ", totalCost=$" + calculateCost() + '}';
    }
}
