import java.util.UUID;

public class Trip {
    public enum Status { REQUESTED, ACCEPTED, IN_PROGRESS, COMPLETED, CANCELLED }

    private final String tripId;
    private final Driver driver;
    private final Passenger passenger;
    private final GeoPoint pickup;
    private final GeoPoint dropoff;

    private Status status;

    private GeoPoint driverLiveLocation;
    private GeoPoint passengerLiveLocation;

    // Permission-safe rating flags (per trip)
    private boolean passengerRatedDriver;
    private boolean driverRatedPassenger;

    public Trip(Driver driver, Passenger passenger, GeoPoint pickup, GeoPoint dropoff) {
        this.tripId = "TRIP-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        this.driver = driver;
        this.passenger = passenger;
        this.pickup = pickup;
        this.dropoff = dropoff;

        this.status = Status.REQUESTED;
        this.driverLiveLocation = driver.getCurrentLocation();
        this.passengerLiveLocation = passenger.getCurrentLocation();

        this.passengerRatedDriver = false;
        this.driverRatedPassenger = false;
    }

    public String getTripId() { return tripId; }
    public Driver getDriver() { return driver; }
    public Passenger getPassenger() { return passenger; }
    public GeoPoint getPickup() { return pickup; }
    public GeoPoint getDropoff() { return dropoff; }

    public Status getStatus() { return status; }
    public void setStatus(Status s) { status = s; }

    public void updateDriverLiveLocation(GeoPoint p) { driverLiveLocation = p; }
    public void updatePassengerLiveLocation(GeoPoint p) { passengerLiveLocation = p; }
    public GeoPoint getDriverLiveLocation() { return driverLiveLocation; }
    public GeoPoint getPassengerLiveLocation() { return passengerLiveLocation; }

    // Rating flags
    public boolean hasPassengerRatedDriver() { return passengerRatedDriver; }
    public boolean hasDriverRatedPassenger() { return driverRatedPassenger; }
    public void markPassengerRatedDriver() { passengerRatedDriver = true; }
    public void markDriverRatedPassenger() { driverRatedPassenger = true; }

    public String getSummary() {
        return tripId + " | " + status +
                "\nDriver: " + driver.getName() + " | " + driver.getCar().getDescription() +
                "\nPassenger: " + passenger.getName() +
                "\nPickup: " + pickup +
                "\nDropoff: " + dropoff +
                "\nLive (Passenger sees driver at): " + driverLiveLocation +
                "\nLive (Driver sees passenger at): " + passengerLiveLocation;
    }
}
