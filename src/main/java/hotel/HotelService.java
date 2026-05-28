package hotel;

import java.util.HashMap;
import java.util.Map;

// HW2: HotelService is now abstract and implements Chargeable.
// Subclasses must provide their own calculateCost() implementation.
public abstract class HotelService implements Chargeable {

    private String serviceId;
    private String description;
    protected double baseCost;      // protected: subclasses can read/use it
    private int assignedUserId;

    // HW4: dynamic pricing map (discount code -> percentage off)
    private Map<String, Double> discountCodes;

    public HotelService(String serviceId, String description, double baseCost, int assignedUserId) {
        this.serviceId       = serviceId;
        this.description     = description;
        this.baseCost        = baseCost;
        this.assignedUserId  = assignedUserId;
        this.discountCodes   = new HashMap<>();
    }

    // ── Chargeable – abstract, each subclass defines its own logic ───────────
    @Override
    public abstract double calculateCost();

    // ── Homework 3 – Task 15 ─────────────────────────────────────────────────
    public void validateDiscountCodes(char[] codes) {
        for (char code : codes) {
            if (code < 'A' || code > 'Z') {
                System.out.println("Invalid discount code: '" + code + "' – must be uppercase A-Z.");
            } else {
                System.out.println("Code '" + code + "' is valid.");
            }
        }
    }

    // ── Homework 3 – Task 19 ─────────────────────────────────────────────────
    public static void applyTierDiscounts(double[] costs, char[] tiers) {
        if (costs.length != tiers.length) {
            System.out.println("Error: arrays must be the same length.");
            return;
        }
        for (int i = 0; i < costs.length; i++) {
            double original = costs[i];
            double finalCost;
            switch (tiers[i]) {
                case 'A':
                    finalCost = original * 0.90;
                    System.out.printf("Tier A | $%.2f -> $%.2f (10%% off)%n", original, finalCost);
                    break;
                case 'B':
                    finalCost = original * 0.80;
                    System.out.printf("Tier B | $%.2f -> $%.2f (20%% off)%n", original, finalCost);
                    break;
                case 'C':
                    finalCost = original * 0.70;
                    System.out.printf("Tier C | $%.2f -> $%.2f (30%% off)%n", original, finalCost);
                    break;
                default:
                    System.out.println("Unrecognised tier '" + tiers[i] + "' at index " + i + " – no discount applied.");
            }
        }
    }

    // ── Homework 4 – Dynamic discount map ───────────────────────────────────
    public void addDiscountCode(String code, double percentage) {
        discountCodes.put(code, percentage);
    }

    public void applyDiscount(String discountCode) {
        if (discountCodes.containsKey(discountCode)) {
            double discount = discountCodes.get(discountCode);
            double newCost  = baseCost * (1 - discount);
            System.out.printf("Discount '%s' applied (%.0f%% off): $%.2f -> $%.2f%n",
                    discountCode, discount * 100, baseCost, newCost);
            baseCost = newCost;
        } else {
            System.out.println("Discount code '" + discountCode + "' not found.");
        }
    }

    public String getServiceId()        { return serviceId; }
    public String getDescription()      { return description; }
    public double getBaseCost()         { return baseCost; }
    public int getAssignedUserId()      { return assignedUserId; }

    @Override
    public String toString() {
        return "HotelService{id='" + serviceId + "', desc='" + description + "', cost=$" + baseCost + '}';
    }
}
