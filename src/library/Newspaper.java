package library;

/**
 * Concrete implementation for Newspaper resources.
 */
public class Newspaper extends AbstractLibraryResource {

    private final String publicationDate;

    public Newspaper(String title, String publicationDate) {
        super(title);
        this.publicationDate = publicationDate;
    }

    public String getPublicationDate() {
        return publicationDate;
    }

    @Override
    public String getResourceType() {
        return "Newspaper";
    }
}
