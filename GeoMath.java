public class GeoMath {
    // Rough distance using Pythagorean approximation for small distances.
    // (Good enough for a school demo; not a real GPS distance.)
    public static double distanceKm(GeoPoint a, GeoPoint b) {
        double dLat = a.getLat() - b.getLat();
        double dLon = a.getLon() - b.getLon();
        double approx = Math.sqrt(dLat * dLat + dLon * dLon) * 111.0;
        return approx;
    }
}
