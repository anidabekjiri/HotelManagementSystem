package hotel;

public class LaundryService extends HotelService {

    private int numberOfItems;

    // Constructor
    public LaundryService(String serviceId, String description, double baseCost, int numberOfItems) {
        super(serviceId, description, baseCost);
        this.numberOfItems = numberOfItems;
    }

    @Override
    public double calculateCost() {
        return getBaseCost() * numberOfItems;
    }

    @Override
    public String toString() {
        return "LaundryService{" +
                "serviceId='" + getServiceId() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", numberOfItems=" + numberOfItems +
                ", totalCost=" + calculateCost() +
                '}';
    }
}