public abstract class Room implements Reservable {
    private final int roomNumber;
    private final String type;
    private final int capacity;
    private final double ratePerNight;
    private String status;
    private String guestName;

    public Room(int roomNumber, String type, int capacity, double ratePerNight) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.capacity = capacity;
        this.ratePerNight = ratePerNight;
        this.status = "Vacant";
        this.guestName = "";
    }

    public abstract double computeCost(int nights);

    public double getExtras(int nights) {
        return 0;
    }

    public String getExtrasLabel() {
        return "None";
    }

    @Override
    public void reserve(String guestName) {
        this.status = "Reserved";
        this.guestName = guestName;
    }

    @Override
    public void checkOut() {
        this.status = "Vacant";
        this.guestName = "";
    }

    public boolean isReserved() {
        return status.equals("Reserved");
    }

    public void displayInfo() {
        String guestInfo = isReserved() ? " (" + guestName + ")" : "";
        System.out.printf("%-6d %-10s %-9d PHP %,9.2f   %s%s%n",
                roomNumber, type, capacity, ratePerNight, status, guestInfo);
    }

    public int getRoomNumber()      { return roomNumber; }
    public String getType()         { return type; }
    public int getCapacity()        { return capacity; }
    public double getRatePerNight() { return ratePerNight; }
    public String getStatus()       { return status; }
    public String getGuestName()    { return guestName; }
}