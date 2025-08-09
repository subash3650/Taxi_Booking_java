public class Ride {
    private int id;
    private int driverId;
    private int customerId;
    private int sourceId;
    private int destinationId;
    private int distance;
    private int fare;        // Fare = distance * 10
    private int commission;
    public Ride(int id, int driverId, int customerId, int sourceId, int destinationId,
                int distance, int fare, int commission) {
        this.id = id;
        this.driverId = driverId;
        this.customerId = customerId;
        this.sourceId = sourceId;
        this.destinationId = destinationId;
        this.distance = distance;
        this.fare = fare;
        this.commission = commission;
    }
    public int getDriverId() { return driverId; }
    public int getCustomerId() { return customerId; }
    public int getSourceId() { return sourceId; }
    public int getDestinationId() { return destinationId; }
    public int getFare() { return fare; }
    public int getCommission() { return commission; }
}
