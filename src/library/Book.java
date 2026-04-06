package library;

/**
 * Concrete implementation for Book resources.
 * Open/Closed Principle: New resource types can be added
 * without modifying existing code.
 */
public class Book extends AbstractLibraryResource {

    private final String author;

    public Book(String title, String author) {
        super(title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String getResourceType() {
        return "Book";
    }
}
