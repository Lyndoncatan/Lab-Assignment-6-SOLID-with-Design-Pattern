package library;

import java.util.ArrayList;
import java.util.List;

/**
 * Refactored Student class.
 * 
 * BEFORE (Violates DIP):
 *   - borrowBook(String title)
 *   - borrowJournal(String title)
 *   - borrowNewspaper(String title)
 *   → Student depended directly on concrete resource types.
 *   → Adding a new resource type required modifying the Student class.
 * 
 * AFTER (Follows DIP):
 *   - borrowResource(LibraryResource resource)
 *   - returnResource(LibraryResource resource)
 *   → Student depends only on the LibraryResource abstraction.
 *   → New resource types can be introduced without touching this class.
 * 
 * This class has a single responsibility (SRP): managing a student's
 * borrowed resources. It does not know or care about specific resource types.
 */
public class Student {

    private final String studentId;
    private final String name;
    private final List<LibraryResource> borrowedResources;

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
        this.borrowedResources = new ArrayList<>();
    }

    /**
     * Borrows any library resource. The method accepts the LibraryResource
     * abstraction, so it works with Book, Journal, Thesis, AudioBook,
     * EJournal, or any future resource type — without modification.
     *
     * @param resource the library resource to borrow
     * @return true if the resource was successfully borrowed, false otherwise
     */
    public boolean borrowResource(LibraryResource resource) {
        if (resource == null) {
            System.out.println("  [FAILED] Cannot borrow a null resource.");
            return false;
        }

        if (!resource.isAvailable()) {
            System.out.println("  [FAILED] " + resource.getResourceType()
                    + " \"" + resource.getTitle() + "\" is not available.");
            return false;
        }

        resource.markAsBorrowed();
        borrowedResources.add(resource);
        System.out.println("  [SUCCESS] " + name + " borrowed "
                + resource.getResourceType() + ": \"" + resource.getTitle() + "\"");
        return true;
    }

    /**
     * Returns a previously borrowed resource.
     *
     * @param resource the library resource to return
     * @return true if the resource was successfully returned, false otherwise
     */
    public boolean returnResource(LibraryResource resource) {
        if (resource == null) {
            System.out.println("  [FAILED] Cannot return a null resource.");
            return false;
        }

        if (!borrowedResources.contains(resource)) {
            System.out.println("  [FAILED] " + name + " did not borrow "
                    + resource.getResourceType() + ": \"" + resource.getTitle() + "\"");
            return false;
        }

        resource.markAsReturned();
        borrowedResources.remove(resource);
        System.out.println("  [SUCCESS] " + name + " returned "
                + resource.getResourceType() + ": \"" + resource.getTitle() + "\"");
        return true;
    }

    /**
     * Returns an unmodifiable view of the student's currently borrowed resources.
     */
    public List<LibraryResource> getBorrowedResources() {
        return new ArrayList<>(borrowedResources);
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Student{id='" + studentId + "', name='" + name
                + "', borrowedCount=" + borrowedResources.size() + "}";
    }
}
