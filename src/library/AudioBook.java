package library;

/**
 * Future resource type: AudioBook.
 * Demonstrates how the system can seamlessly accommodate new resource types
 * WITHOUT modifying any existing code (Open/Closed Principle).
 * The Student class can borrow this resource using the same borrowResource() method
 * because it depends on the LibraryResource abstraction, not concrete types (DIP).
 */
public class AudioBook extends AbstractLibraryResource {

    private final String narrator;
    private final int durationMinutes;

    public AudioBook(String title, String narrator, int durationMinutes) {
        super(title);
        this.narrator = narrator;
        this.durationMinutes = durationMinutes;
    }

    public String getNarrator() {
        return narrator;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public String getResourceType() {
        return "Audio Book";
    }
}
