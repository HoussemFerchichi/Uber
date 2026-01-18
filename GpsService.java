public class GpsService {

    public void updateDriverLocation(Driver driver, GeoPoint newLoc) {
        driver.setCurrentLocation(newLoc);
    }

    public void updatePassengerLocation(Passenger passenger, GeoPoint newLoc) {
        passenger.setCurrentLocation(newLoc);
    }

    public void syncTripLocations(Trip trip) {
        // Passenger sees driver location
        trip.updateDriverLiveLocation(trip.getDriver().getCurrentLocation());
        // Driver sees passenger location
        trip.updatePassengerLiveLocation(trip.getPassenger().getCurrentLocation());
    }
}
