public class Driver extends User {
    private final Car car;
    private boolean online;
    private GeoPoint currentLocation;

    public Driver(String name, Car car) {
        super(name);
        this.car = car;
        this.online = false;
        this.currentLocation = new GeoPoint(0, 0);
    }

    public Car getCar() { return car; }

    public boolean isOnline() { return online; }
    public void goOnline() { online = true; }
    public void goOffline() { online = false; }

    public GeoPoint getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(GeoPoint p) { currentLocation = p; }

    @Override
    public String getProfileCard() {
        return super.getProfileCard() + " | car: " + car.getDescription();
    }
}
