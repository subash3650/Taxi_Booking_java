public class Location {
    private int id;
    private char name;
    private int distance;
    public Location(int id, char name, int distance) {
        this.id = id;
        this.name = name;
        this.distance = distance;
    }
    public int getId() { return id; }
    public char getName() { return name; }
    public int getDistance() { return distance; }
}