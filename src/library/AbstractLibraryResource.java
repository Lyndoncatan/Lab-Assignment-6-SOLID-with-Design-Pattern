package library;

/**
 * Abstract base class that provides common implementation for all library resources.
 * This eliminates code duplication across concrete resource types (DRY principle)
 * while keeping each subclass focused on its own specifics (SRP).
 */
public abstract class AbstractLibraryResource implements LibraryResource {

    private final String title;
    private boolean available;

    public AbstractLibraryResource(String title) {
        this.title = title;
        this.available = true;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void markAsBorrowed() {
        this.available = false;
    }

    @Override
    public void markAsReturned() {
        this.available = true;
    }

    @Override
    public String toString() {
        return getResourceType() + ": \"" + title + "\" [" + (available ? "Available" : "Borrowed") + "]";
    }
}
