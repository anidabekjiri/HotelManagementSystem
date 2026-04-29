package hotel;

public class RoomService extends HotelService {

    private int numberOfItems;

    // Constructor
    public RoomService(String serviceId, String description, double baseCost, int numberOfItems) {
        super(serviceId, description, baseCost);
        this.numberOfItems = numberOfItems;
    }

    @Override
    public double calculateCost() {
        return getBaseCost() * numberOfItems;
    }

    @Override
    public String toString() {
        return "RoomService{" +
                "serviceId='" + getServiceId() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", numberOfItems=" + numberOfItems +
                ", totalCost=" + calculateCost() +
                '}';
    }
}