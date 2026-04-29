package hotel;

public abstract class HotelService implements Chargeable {

    private String serviceId;
    private String description;
    private double baseCost;

    // Constructor
    public HotelService(String serviceId, String description, double baseCost) {
        this.serviceId = serviceId;
        this.description = description;
        this.baseCost = baseCost;
    }

    // Getters
    public String getServiceId() { return serviceId; }
    public String getDescription() { return description; }
    public double getBaseCost() { return baseCost; }

    // Abstract method - each service calculates cost differently
    public abstract double calculateCost();

    // getCost from Chargeable interface
    @Override
    public double getCost() {
        return calculateCost();
    }

    @Override
    public String toString() {
        return "HotelService{" +
                "serviceId='" + serviceId + '\'' +
                ", description='" + description + '\'' +
                ", baseCost=" + baseCost +
                '}';
    }
}
