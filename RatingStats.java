public class RatingStats {
    private float total;
    private int count;

    public RatingStats() {
        total = 0.0f;
        count = 0;
    }

    public void add(float stars) {
        total += stars;
        count++;
    }

    public float getAverage() {
        if (count == 0) return 0.0f;
        return total / count;
    }

    public int getCount() {
        return count;
    }
}
