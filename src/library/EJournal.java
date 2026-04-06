package library;

/**
 * Future resource type: EJournal (Electronic Journal).
 * Another example of how the system scales to new resource types
 * without any modification to the Student or existing resource classes.
 */
public class EJournal extends AbstractLibraryResource {

    private final String url;
    private final String volume;

    public EJournal(String title, String url, String volume) {
        super(title);
        this.url = url;
        this.volume = volume;
    }

    public String getUrl() {
        return url;
    }

    public String getVolume() {
        return volume;
    }

    @Override
    public String getResourceType() {
        return "E-Journal";
    }
}
