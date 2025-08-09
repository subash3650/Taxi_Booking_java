import java.util.ArrayList;

public class TaxiDriver {
    private int id;
    private String name;
    private String password;
    private int age;
    private String gender;
    private int locationId;
    private int tripCount;
    private int skipCount;
    private ArrayList<Ride> rideHistory;

    public TaxiDriver(int id, String name, String password, int age, String gender, int locationId) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.age = age;
        this.gender = gender;
        this.locationId = locationId;
        this.tripCount = 0;
        this.skipCount = 0;
        this.rideHistory = new ArrayList<>();
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public int getLocationId() { return locationId; }
    public void setLocationId(int locId) { this.locationId = locId; }
    public int getTripCount() { return tripCount; }
    public void incrementTripCount() { this.tripCount++; }
    public int getSkipCount() { return skipCount; }
    public void setSkipCount(int skip) { this.skipCount = skip; }
    public void decrementSkipCount() { if (skipCount > 0) skipCount--; }
    public ArrayList<Ride> getRideHistory() { return rideHistory; }
    public void addRide(Ride r) { rideHistory.add(r); }
}