package thirdeye.v2;

public class MatchResult {
    private final String id;
    private final String name;
    private final String crime;
    private final String city;
    private final float similarity;
    private final byte[] imageBytes;

    public MatchResult(String id, String name, String crime, String city, float similarity, byte[] imageBytes) {
        this.id = id;
        this.name = name;
        this.crime = crime;
        this.city = city;
        this.similarity = similarity;
        this.imageBytes = imageBytes;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getCrime() { return crime; }
    public String getCity() { return city; }
    public float getSimilarity() { return similarity; }
    public byte[] getImageBytes() { return imageBytes; }

    @Override
    public String toString() {
        return String.format("Match Found: %s | Crime: %s | City: %s | Similarity: %.2f%%", name, crime, city, similarity);
    }
}
