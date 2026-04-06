package library;

/**
 * Concrete implementation for Journal resources.
 */
public class Journal extends AbstractLibraryResource {

    private final String volume;

    public Journal(String title, String volume) {
        super(title);
        this.volume = volume;
    }

    public String getVolume() {
        return volume;
    }

    @Override
    public String getResourceType() {
        return "Journal";
    }
}
