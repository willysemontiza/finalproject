public class DeluxeRoom extends Room {
    private static final double BREAKFAST_PER_NIGHT = 250.00;

    public DeluxeRoom(int roomNumber, int capacity, double ratePerNight) {
        super(roomNumber, "Deluxe", capacity, ratePerNight);
    }

    @Override
    public double getExtras(int nights) {
        return BREAKFAST_PER_NIGHT * nights;
    }

    @Override
    public String getExtrasLabel() {
        return "Breakfast";
    }

    @Override
    public double computeCost(int nights) {
        return getRatePerNight() * nights + getExtras(nights);
    }
}