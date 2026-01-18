public class RideService {
    private final DriverPool driverPool;
    private final GpsService gps;

    public RideService() {
        this.driverPool = new DriverPool();
        this.gps = new GpsService();
    }

    public void registerDriver(Driver d) {
        driverPool.addDriver(d);
    }

    public Trip requestRide(Passenger passenger, GeoPoint pickup, GeoPoint dropoff) {
        gps.updatePassengerLocation(passenger, pickup);

        Driver assigned = driverPool.findNearestOnlineDriver(pickup);
        if (assigned == null) {
            throw new IllegalStateException("No drivers available right now.");
        }

        Trip trip = new Trip(assigned, passenger, pickup, dropoff);
        trip.setStatus(Trip.Status.ACCEPTED);
        trip.setStatus(Trip.Status.IN_PROGRESS);

        gps.syncTripLocations(trip);
        return trip;
    }

    public void updateDriverLocation(Trip trip, GeoPoint newLoc) {
        gps.updateDriverLocation(trip.getDriver(), newLoc);
        gps.syncTripLocations(trip);
        System.out.println("GPS: Driver " + trip.getDriver().getName() + " -> " + newLoc);
    }

    public void updatePassengerLocation(Trip trip, GeoPoint newLoc) {
        gps.updatePassengerLocation(trip.getPassenger(), newLoc);
        gps.syncTripLocations(trip);
        System.out.println("GPS: Passenger " + trip.getPassenger().getName() + " -> " + newLoc);
    }

    public void finishTrip(Trip trip) {
        trip.setStatus(Trip.Status.COMPLETED);
        gps.syncTripLocations(trip);
        System.out.println(trip.getSummary());
    }

    /* ===================== PERMISSION-SAFE RATINGS ===================== */

    // Passenger rates the driver for THIS trip
    public void rateDriverForTrip(Trip trip, Passenger raterPassenger, float stars) {
        RatingPolicy.validateStars(stars);
        requireCompleted(trip);

        // must be the passenger of this trip
        if (raterPassenger != trip.getPassenger()) {
            throw new SecurityException("Only the passenger in this trip can rate the driver.");
        }

        // extra safety: prevent same-user rating by id (works even if types differ)
        if (trip.getPassenger().getId().equals(trip.getDriver().getId())) {
            throw new SecurityException("Self-rating is not allowed.");
        }

        // only once
        if (trip.hasPassengerRatedDriver()) {
            throw new IllegalStateException("Passenger already rated the driver for this trip.");
        }

        trip.getDriver().receiveRating(stars);
        trip.markPassengerRatedDriver();

        System.out.println(raterPassenger.getName() + " rated driver " +
                trip.getDriver().getName() + " -> " + stars);
    }

    // Driver rates the passenger for THIS trip
    public void ratePassengerForTrip(Trip trip, Driver raterDriver, float stars) {
        RatingPolicy.validateStars(stars);
        requireCompleted(trip);

        // must be the driver of this trip
        if (raterDriver != trip.getDriver()) {
            throw new SecurityException("Only the driver in this trip can rate the passenger.");
        }

        // extra safety: prevent same-user rating by id
        if (trip.getPassenger().getId().equals(trip.getDriver().getId())) {
            throw new SecurityException("Self-rating is not allowed.");
        }

        // only once
        if (trip.hasDriverRatedPassenger()) {
            throw new IllegalStateException("Driver already rated the passenger for this trip.");
        }

        trip.getPassenger().receiveRating(stars);
        trip.markDriverRatedPassenger();

        System.out.println(raterDriver.getName() + " rated passenger " +
                trip.getPassenger().getName() + " -> " + stars);
    }

    private void requireCompleted(Trip trip) {
        if (trip.getStatus() != Trip.Status.COMPLETED) {
            throw new IllegalStateException("Trip must be COMPLETED before ratings are allowed.");
        }
    }
}
