public class Passenger extends User {
    private GeoPoint currentLocation;

    public Passenger(String name) {
        super(name);
        this.currentLocation = new GeoPoint(0, 0);
    }

    public GeoPoint getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(GeoPoint p) { currentLocation = p; }
}
