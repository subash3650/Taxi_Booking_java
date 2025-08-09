import java.util.ArrayList;

public class Customer {
    private int id;
    private String name;
    private String password;
    private int age;
    private String gender;
    private ArrayList<Ride> rideHistory;
    public Customer(int id, String name, String password, int age, String gender) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.age = age;
        this.gender = gender;
        this.rideHistory = new ArrayList<>();
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPassword() { return password; }
    public ArrayList<Ride> getRideHistory() { return rideHistory; }
    public void addRide(Ride r) { rideHistory.add(r); }
}