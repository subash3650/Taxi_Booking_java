import java.util.*;

public class Mainclass {
    static HashMap<String, TaxiDriver> driverMap = new HashMap<>();
    static HashMap<String, Customer> customerMap = new HashMap<>();
    static ArrayList<TaxiDriver> drivers = new ArrayList<>();
    static ArrayList<Customer> customers = new ArrayList<>();
    static ArrayList<Location> locations = new ArrayList<>();
    static HashMap<Character, Location> locationMap = new HashMap<>();
    HashMap<Integer, ArrayList<Trip>> CustDetails = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    static int nextCustomerId = 5;
    static int nextDriverId = 5;
    static int nextLocationId = 9;
    static int nextRideId = 1;
    public static void main(String[] args) {
        drivers.add(new TaxiDriver(1, "aaa", "111", 43, "M", 4));
        drivers.add(new TaxiDriver(2, "bbb", "222", 31, "M", 7));
        drivers.add(new TaxiDriver(3, "ccc", "333", 38, "F", 8));
        drivers.add(new TaxiDriver(4, "ddd", "444", 28, "F", 1));
        for (TaxiDriver d : drivers)  driverMap.put(d.getName(), d);
        customers.add(new Customer(1, "zz", "99", 25, "F"));
        customers.add(new Customer(2, "yy", "88", 61, "M"));
        customers.add(new Customer(3, "xx", "77", 22, "M"));
        customers.add(new Customer(4, "ww", "66", 36, "F"));
        for (Customer c : customers) customerMap.put(c.getName(), c);
        locations.add(new Location(1, 'A', 0));
        locations.add(new Location(3, 'C', 4));
        locations.add(new Location(4, 'D', 7));
        locations.add(new Location(6, 'F', 9));
        locations.add(new Location(2, 'B', 15));
        locations.add(new Location(7, 'G', 18));
        locations.add(new Location(8, 'H', 20));
        locations.add(new Location(5, 'E', 23));
        Collections.sort(locations, Comparator.comparingInt(Location::getDistance));
        for (Location loc : locations) locationMap.put(loc.getName(), loc);
        while (true) {
            System.out.println("\nWelcome to ZULA!!");
            System.out.println("1. Driver Login");
            System.out.println("2. Customer Login");
            System.out.println("3. Administrator");
            System.out.println("4. Quit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    driverLogin();
                    break;
                case 2:
                    customerMenu();
                    break;
                case 3:
                    adminMenu();
                    break;
                case 4:
                    System.out.println("Thank you for using ZULA. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
    static void driverLogin() {
        System.out.print("Enter Driver Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Password: ");
        String pwd = sc.nextLine();
        TaxiDriver drv = driverMap.get(name);
        if (drv == null) {
            System.out.println("Driver not found.");
            return;
        }
        if (!drv.getPassword().equals(pwd)) {
            System.out.println("Password mismatch.");
            return;
        }
        System.out.println("Login Successful. Welcome, " + drv.getName());
        while (true) {
            System.out.println("\nDriver Menu:");
            System.out.println("1. View Ride History");
            System.out.println("2. Logout");
            System.out.print("Choose an option: ");
            int ch = sc.nextInt();
            sc.nextLine();
            if (ch == 1) {
                System.out.println("Ride History for Driver " + drv.getName() + ":");
                System.out.println("Source  Destination  CustomerID  Commission  Fare");
                for (Ride r : drv.getRideHistory()) {
                    Location src = findLocationById(r.getSourceId());
                    Location dest = findLocationById(r.getDestinationId());
                    System.out.printf("%-7s %-12s %-11d %-10d %d\n",
                            src.getName(), dest.getName(), r.getCustomerId(), r.getCommission(), r.getFare());
                }
            } else if (ch == 2) {
                System.out.println("Logging out driver " + drv.getName());
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
    static void customerMenu() {
        System.out.print("Enter 1 to Login or 2 to Sign Up: ");
        int opt = sc.nextInt();
        sc.nextLine();
        Customer cust = null;
        if (opt == 1) {
            System.out.print("Enter Customer Name: ");
            String cid = sc.next();
            sc.nextLine();
            System.out.print("Enter Password: ");
            String pwd = sc.nextLine();
            cust = customerMap.get(cid);
            if (cust == null) {
                System.out.println("Customer ID not found.");
                return;
            }
            if (!cust.getPassword().equals(pwd)) {
                System.out.println("Password mismatch.");
                return;
            }
            System.out.println("Login Successful. Welcome, " + cust.getName());
        } else if (opt == 2) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Password: ");
            String pwd = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Gender (M/F): ");
            String g = sc.nextLine();
            cust = new Customer(nextCustomerId, name, pwd, age, g);
            customers.add(cust);
            customerMap.put(name, cust);
            System.out.println("Account created. Your Customer ID is " + nextCustomerId);
            nextCustomerId++;
        } else {
            System.out.println("Invalid option.");
            return;
        }
        while (true) {
            System.out.println("\nCustomer Menu for " + cust.getName() + ":");
            System.out.println("1. Book a Cab");
            System.out.println("2. View Ride History");
            System.out.println("3. Logout");
            System.out.print("Choose an option: ");
            int ch = sc.nextInt();
            sc.nextLine();
            if (ch == 1) {
                bookCab(cust);
            } else if (ch == 2) {
                System.out.println("Ride History for Customer " + cust.getName() + ":");
                System.out.println("Source  Destination  CabID  Fare");
                for (Ride r : cust.getRideHistory()) {
                    Location src = findLocationById(r.getSourceId());
                    Location dest = findLocationById(r.getDestinationId());
                    System.out.printf("%-7s %-12s %-5d %d\n",
                            src.getName(), dest.getName(), r.getDriverId(), r.getFare());
                }
            } else if (ch == 3) {
                System.out.println("Logging out customer " + cust.getName());
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
    static void bookCab(Customer cust) {
        System.out.println("Current Cab Locations:");
        Map<Character, List<Integer>> locToDrivers = new TreeMap<>();
        for (TaxiDriver d : drivers) {
            char locChar = findLocationById(d.getLocationId()).getName();
            locToDrivers.computeIfAbsent(locChar, k -> new ArrayList<>()).add(d.getId());
        }
        for (char loc : locToDrivers.keySet()) {
            System.out.print(loc + " -> ");
            System.out.println(locToDrivers.get(loc));
        }
        System.out.print("Enter source location (letter): ");
        char sourceChar = sc.nextLine().charAt(0);
        System.out.print("Enter destination location (letter): ");
        char destChar = sc.nextLine().charAt(0);
        if(sourceChar ==  destChar) {
            System.out.println("Source and Destinations are same");
            return;
        }
        Location source = locationMap.get(sourceChar);
        Location dest = locationMap.get(destChar);
        if (source == null || dest == null) {
            System.out.println("Invalid source or destination.");
            return;
        }
        TaxiDriver bestDriver = null;
        int minDist = Integer.MAX_VALUE;
        for (TaxiDriver d : drivers) {
            if (d.getSkipCount() > 0) {
                d.decrementSkipCount();
                continue;
            }
            int driverLoc = findLocationById(d.getLocationId()).getDistance();
            int dist = Math.abs(driverLoc - source.getDistance());
            if (dist < minDist) {
                minDist = dist;
                bestDriver = d;
            } else if (dist == minDist && bestDriver != null) {
                if (d.getLocationId() == bestDriver.getLocationId()
                        && d.getTripCount() < bestDriver.getTripCount()) {
                    bestDriver = d;
                }
            }
        }
        if (bestDriver == null) {
            System.out.println("No cabs available right now.");
            return;
        }
        int rideDist = Math.abs(dest.getDistance() - source.getDistance());
        int fare = rideDist * 10;
        int commission = fare * 30 / 100;
        System.out.println("Nearest cab is Driver ID " + bestDriver.getId()
                + ". Estimated fare: Rs." + fare);
        System.out.print("Confirm booking? (Y/N): ");
        char conf = sc.nextLine().charAt(0);
        if (conf == 'Y' || conf == 'y') {
            bestDriver.incrementTripCount();
            bestDriver.setSkipCount(1);
            bestDriver.setLocationId(dest.getId());
            Ride ride = new Ride(nextRideId++, bestDriver.getId(), cust.getId(),
                    source.getId(), dest.getId(), rideDist, fare, commission);
            bestDriver.addRide(ride);
            cust.addRide(ride);
            System.out.println("Booking confirmed! Driver " + bestDriver.getName() + " will arrive shortly.");
            //Trip curTrip = new Trip(source, dest, )
        } else {
            System.out.println("Booking cancelled.");
        }
    }
    static void adminMenu() {
        while (true) {
            System.out.println("\n*** Admin Menu ***");
            System.out.println("1. Add Location");
            System.out.println("2. Remove Location");
            System.out.println("3. View All Locations");
            System.out.println("4. View Cab Summaries");
            System.out.println("5. Back to Main Menu");
            System.out.println(("6. Add new Cab"));
            System.out.println("7. Customers Summary");
            System.out.print("Choose an option: ");
            int ch = sc.nextInt();
            sc.nextLine();
            if (ch == 1) {
                System.out.print("Enter new location name (letter): ");
                char name = sc.nextLine().charAt(0);
                System.out.print("Enter distance from origin: ");
                int dist = sc.nextInt();
                sc.nextLine();
                Location newLoc = new Location(nextLocationId++, name, dist);
                int i = 0;
                while (i < locations.size() && locations.get(i).getDistance() < dist) i++;
                locations.add(i, newLoc);
                locationMap.put(name, newLoc);
                System.out.println("Location " + name + " added.");
            } else if (ch == 2) {
                System.out.print("Enter location name to remove: ");
                char name = sc.nextLine().charAt(0);
                Location loc = locationMap.remove(name);
                if (loc != null) {
                    locations.remove(loc);
                    System.out.println("Location " + name + " removed.");
                } else {
                    System.out.println("Location not found.");
                }
            } else if (ch == 3) {
                System.out.println("All locations (sorted by distance):");
                for (Location loc : locations) {
                    System.out.println(loc.getName() + " (Distance: " + loc.getDistance() + ")");
                }
            } else if (ch == 4) {
                for (TaxiDriver d : drivers) {
                    System.out.println("\nCab Id: " + d.getId() + " (Driver: " + d.getName() + ")");
                    int totalFare = 0, totalComm = 0;
                    for (Ride r : d.getRideHistory()) {
                        totalFare += r.getFare();
                        totalComm += r.getCommission();
                    }
                    System.out.println("Total Number of Trips: " + d.getTripCount());
                    System.out.println("Total Fare Collected: " + totalFare);
                    System.out.println("Total ZULA Commission: " + totalComm);
                    System.out.println("Trip Details:");
                    if (d.getRideHistory().isEmpty()) {
                        System.out.println("No trips were given.");
                    } else {
                        System.out.println("Source Dest CustomerID Fare Comm");
                        for (Ride r : d.getRideHistory()) {
                            Location s = findLocationById(r.getSourceId());
                            Location t = findLocationById(r.getDestinationId());
                            System.out.printf("  %c     %c      %d     %d    %d\n",
                                    s.getName(), t.getName(), r.getCustomerId(), r.getFare(), r.getCommission());
                        }
                    }
                }
            } else if (ch == 5) {
                break;
            } else if (ch == 6) {
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Password: ");
                String pwd = sc.nextLine();
                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Gender (M/F): ");
                String g = sc.nextLine();
                for (Location loc : locations) {
                    System.out.println(loc.getName() + " " + loc.getId());
                }
                System.out.println("Enter the Location ID");
                int loc=sc.nextInt();
                TaxiDriver drive = new TaxiDriver(nextDriverId, name, pwd, age, g, loc);
                drivers.add(drive);
                driverMap.put(name, drive);
                System.out.println("Account created. Your Customer ID is " + nextDriverId);
                nextDriverId++;
            }
            else if(ch == 7) {

            }
            else {
                System.out.println("Invalid choice.");
            }
        }
    }
    static Location findLocationById(int id) {
        for (Location loc : locations) {
            if (loc.getId() == id) return loc;
        }
        return null;
    }
}
