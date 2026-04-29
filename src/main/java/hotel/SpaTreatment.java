package hotel;

public class SpaTreatment extends HotelService {

    private int durationMinutes;

    // Constructor
    public SpaTreatment(String serviceId, String description, double baseCost, int durationMinutes) {
        super(serviceId, description, baseCost);
        this.durationMinutes = durationMinutes;
    }

    @Override
    public double calculateCost() {
        // Charge extra 50% for sessions longer than 60 minutes
        if (durationMinutes > 60) {
            return getBaseCost() * 1.5;
        }
        return getBaseCost();
    }

    @Override
    public String toString() {
        return "SpaTreatment{" +
                "serviceId='" + getServiceId() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", durationMinutes=" + durationMinutes +
                ", totalCost=" + calculateCost() +
                '}';
    }
}
