public class DriverPool {
    private Driver[] drivers;
    private int size;

    public DriverPool() {
        drivers = new Driver[10];
        size = 0;
    }

    public void addDriver(Driver d) {
        ensureCapacity();
        drivers[size++] = d;
    }

    public Driver findNearestOnlineDriver(GeoPoint pickup) {
        Driver best = null;
        double bestDist = Double.POSITIVE_INFINITY;

        for (int i = 0; i < size; i++) {
            Driver d = drivers[i];
            if (d != null && d.isOnline()) {
                double dist = GeoMath.distanceKm(d.getCurrentLocation(), pickup);
                if (dist < bestDist) {
                    bestDist = dist;
                    best = d;
                }
            }
        }
        return best;
    }

    private void ensureCapacity() {
        if (size >= drivers.length) {
            Driver[] bigger = new Driver[drivers.length * 2];
            for (int i = 0; i < drivers.length; i++) {
                bigger[i] = drivers[i];
            }
            drivers = bigger;
        }
    }
}
