public class UberApp {
    public static void main(String[] args) {
        RideService service = new RideService();

        Driver driver = new Driver("Youssef", new Car("Toyota Camry", "Black", "ONT-7H3K2"));
        Passenger passenger = new Passenger("Houssem");

        // Set initial driver location BEFORE trip exists
        driver.setCurrentLocation(new GeoPoint(45.4200, -75.7000));

        // Register + go online
        service.registerDriver(driver);
        driver.goOnline();

        GeoPoint pickup = new GeoPoint(45.4215, -75.6972);
        GeoPoint dropoff = new GeoPoint(45.3480, -75.7550);

        Trip trip = service.requestRide(passenger, pickup, dropoff);

        System.out.println("\n--- TRIP STARTED ---");
        System.out.println(trip.getSummary());

        // GPS updates during trip
        service.updateDriverLocation(trip, new GeoPoint(45.4220, -75.6950));
        service.updateDriverLocation(trip, new GeoPoint(45.4190, -75.6900));
        service.updateDriverLocation(trip, new GeoPoint(45.4100, -75.7000));

        System.out.println("\n--- TRIP FINISHED ---");
        service.finishTrip(trip);

        // Permission-safe rating (requires trip + correct rater)
        service.rateDriverForTrip(trip, passenger, 4.8f);
        service.ratePassengerForTrip(trip, driver, 5.0f);

        System.out.println("\n--- UPDATED PROFILES ---");
        System.out.println(driver.getProfileCard());
        System.out.println(passenger.getProfileCard());

        // Uncomment to test security:
        // service.rateDriverForTrip(trip, passenger, 4.0f); // should throw: already rated
        // Driver fakeDriver = new Driver("Fake", new Car("Honda", "Red", "FAKE"));
        // service.ratePassengerForTrip(trip, fakeDriver, 5.0f); // should throw: not the trip driver
    }
}
