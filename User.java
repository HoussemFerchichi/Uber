import java.util.UUID;

public abstract class User {
    private final String id;
    private final String name;
    private final RatingStats ratingStats;

    protected User(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.ratingStats = new RatingStats();
    }

    public String getId() { return id; }
    public String getName() { return name; }

    public float getRating() { return ratingStats.getAverage(); }
    public int getNumberOfRatings() { return ratingStats.getCount(); }

    void receiveRating(float stars) {
        ratingStats.add(stars);
    }

    public String getProfileCard() {
        return getClass().getSimpleName() + " | " + name +
                " | rating: " + String.format("%.2f", getRating()) +
                " (" + getNumberOfRatings() + " ratings)";
    }
}
