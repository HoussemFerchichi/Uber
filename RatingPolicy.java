public class RatingPolicy {
    public static void validateStars(float stars) {
        if (stars < 1.0f || stars > 5.0f) {
            throw new IllegalArgumentException("Rating must be between 1.0 and 5.0");
        }
    }
}
