public class Content implements Comparable<Content> {

    public enum Type {
        MOVIE, SERIES
    }

    private String id;
    private String title;
    private Type type;
    private double rating;
    private String genre;

    public Content(String id, String title, Type type, double rating, String genre) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.rating = rating;
        this.genre = genre;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Type getType() {
        return type;
    }

    public double getRating() {
        return rating;
    }

    public String getGenre() {
        return genre;
    }

    // For PriorityQueue: higher rating = higher priority
    @Override
    public int compareTo(Content other) {
        return Double.compare(other.rating, this.rating);
    }

    @Override
    public String toString() {
        return title + " (" + rating + ")";
    }
}
