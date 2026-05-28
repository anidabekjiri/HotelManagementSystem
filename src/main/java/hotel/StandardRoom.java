package hotel;

public class StandardRoom extends Room {

    private double basePrice;

    public StandardRoom(int roomId, double nightlyRate) {
        super(roomId, "Standard", nightlyRate);
        this.basePrice = nightlyRate;
    }

    public void applyDiscountCodes(char[] codes) {
        double price = basePrice;
        for (char code : codes) {
            switch (code) {
                case 'A':
                    price *= 0.90;
                    System.out.println("Code 'A' applied: 10% off -> $" + String.format("%.2f", price));
                    break;
                case 'B':
                    price *= 0.85;
                    System.out.println("Code 'B' applied: 15% off -> $" + String.format("%.2f", price));
                    break;
                case 'C':
                    price *= 0.80;
                    System.out.println("Code 'C' applied: 20% off -> $" + String.format("%.2f", price));
                    break;
                default:
                    if (code >= 'A' && code <= 'Z') {
                        price *= 0.95;
                        System.out.println("Code '" + code + "' applied: 5% off -> $" + String.format("%.2f", price));
                    } else {
                        System.out.println("Invalid discount code: '" + code + "' – skipped.");
                    }
            }
        }
        setNightlyRate(price);
        System.out.println("Final price for Room " + getRoomId() + ": $" + String.format("%.2f", price));
    }

    public double getBasePrice() { return basePrice; }
}