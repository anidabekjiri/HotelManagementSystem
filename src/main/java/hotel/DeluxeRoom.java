package hotel;

public class DeluxeRoom extends Room {

    private int maxBedCapacity;

    public DeluxeRoom(int roomId, double nightlyRate, int maxBedCapacity) {
        super(roomId, "Deluxe", nightlyRate, maxBedCapacity);
        this.maxBedCapacity = maxBedCapacity;
    }

    public boolean checkBedCapacityViolation(int[] guestsPerNight) {
        for (int i = 0; i < guestsPerNight.length; i++) {
            if (guestsPerNight[i] > maxBedCapacity) {
                System.out.println("Capacity violation on night " + (i + 1) +
                        ": " + guestsPerNight[i] + " guests (max " + maxBedCapacity + ")");
                return true;
            }
        }
        return false;
    }

    public int getMaxBedCapacity() { return maxBedCapacity; }
    public int getBedCount() { return maxBedCapacity; }
}