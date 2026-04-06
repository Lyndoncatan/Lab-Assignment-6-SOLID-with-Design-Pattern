package library;

/**
 * Abstraction for all library resources.
 * This interface follows the Interface Segregation Principle (ISP) by
 * defining only the essential contract for borrowable resources.
 * 
 * By depending on this abstraction rather than concrete resource types,
 * both high-level modules (Student) and low-level modules (Book, Journal, etc.)
 * depend on abstractions — satisfying the Dependency Inversion Principle (DIP).
 */
public interface LibraryResource {

    /**
     * Returns the title of the resource.
     */
    String getTitle();

    /**
     * Returns the type/category of the resource (e.g., "Book", "Journal").
     */
    String getResourceType();

    /**
     * Checks whether the resource is currently available for borrowing.
     */
    boolean isAvailable();

    /**
     * Marks the resource as borrowed.
     */
    void markAsBorrowed();

    /**
     * Marks the resource as returned/available.
     */
    void markAsReturned();
}
